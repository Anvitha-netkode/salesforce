package com.sample.integration.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sample.integration.dto.SalesforceRequestDTO;
import com.sample.integration.dto.SalesforceTokenResponse;
import com.sample.integration.model.ErrorDetail;
import com.sample.integration.model.ITSMRequest;
import com.sample.integration.repository.ITSMRequestRepository;

@Service
public class SalesforceService {

    private final RestTemplate restTemplate;
    private final SalesforceAuthService authService;
    private final ITSMRequestRepository itsmRequestRepository;
    private final ObjectMapper mapper = new ObjectMapper();

    private static final String OBJECT_API_NAME = "ITSM_Request__c";

    @Autowired
    public SalesforceService(RestTemplate restTemplate,
                             SalesforceAuthService authService,
                             ITSMRequestRepository itsmRequestRepository) {
        this.restTemplate = restTemplate;
        this.authService = authService;
        this.itsmRequestRepository = itsmRequestRepository;
    }

    public ITSMRequest createRequestInSalesforce(ITSMRequest itsmRequest) {
        SalesforceTokenResponse sfTokenResponse = authService.authenticate();

        try {
            HttpEntity<SalesforceRequestDTO> entity = buildRequestEntity(sfTokenResponse, itsmRequest);

            if (hasSalesforceId(itsmRequest)) {
                // UPDATE (PATCH)
                String updateUrl = sfTokenResponse.getInstanceUrl() + "/services/data/v60.0/sobjects/"
                        + OBJECT_API_NAME + "/" + itsmRequest.getSalesforceId();

                restTemplate.patchForObject(updateUrl, entity, String.class);
                itsmRequest.setSuccess(true);
                itsmRequest.setSyncedAt(LocalDateTime.now());

            } else {
                // CREATE (POST)
                String createUrl = sfTokenResponse.getInstanceUrl() + "/services/data/v60.0/sobjects/" + OBJECT_API_NAME;
                ResponseEntity<String> response = restTemplate.postForEntity(createUrl, entity, String.class);

                JsonNode jsonNode = mapper.readTree(response.getBody());
                handleCreateResponse(jsonNode, itsmRequest);
            }

            return itsmRequestRepository.save(itsmRequest);

        } catch (HttpClientErrorException e) {
            handleHttpClientError(e, itsmRequest);
            return itsmRequestRepository.save(itsmRequest);

        } catch (Exception e) {
            e.printStackTrace();
            itsmRequest.setSuccess(false);
            return itsmRequest;
        }
    }

    // Build Salesforce request
    private HttpEntity<SalesforceRequestDTO> buildRequestEntity(SalesforceTokenResponse sfTokenResponse,
                                                                ITSMRequest itsmRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(sfTokenResponse.getAccessToken());

        SalesforceRequestDTO dto = new SalesforceRequestDTO();
        dto.setDescription(itsmRequest.getDescription());
        dto.setStatus(itsmRequest.getStatus());
        dto.setCategory(itsmRequest.getCategory());
        dto.setDueDate(itsmRequest.getDueDate());

        return new HttpEntity<>(dto, headers);
    }

    // Check if request already has SalesforceId
    private boolean hasSalesforceId(ITSMRequest itsmRequest) {
        return itsmRequest.getSalesforceId() != null && !itsmRequest.getSalesforceId().isEmpty();
    }

    // Handle Salesforce POST response
    private void handleCreateResponse(JsonNode jsonNode, ITSMRequest itsmRequest) {
        if (jsonNode.has("success") && jsonNode.get("success").asBoolean()) {
            itsmRequest.setSuccess(true);
            itsmRequest.setSalesforceId(jsonNode.get("id").asText());
            itsmRequest.setSyncedAt(LocalDateTime.now());
        } else {
            itsmRequest.setSuccess(false);
            itsmRequest.setErrors(parseErrorDetails(jsonNode));
        }
    }

    // Handle Salesforce 4xx/5xx errors
    private void handleHttpClientError(HttpClientErrorException e, ITSMRequest itsmRequest) {
        String errorBody = e.getResponseBodyAsString();
        System.err.println("Salesforce error: " + errorBody);

        try {
            JsonNode errorArray = mapper.readTree(errorBody);
            itsmRequest.setErrors(parseErrorDetails(errorArray));
        } catch (Exception parseEx) {
            parseEx.printStackTrace();
        }
        itsmRequest.setSuccess(false);
    }
    
    private List<ErrorDetail> parseErrorDetails(JsonNode errorArray) {
        List<ErrorDetail> errorDetails = new ArrayList<>();
        if (errorArray != null && errorArray.isArray()) {
            for (JsonNode errorNode : errorArray) {
                ErrorDetail detail = new ErrorDetail();
                // Set status code
                if (errorNode.has("statusCode")) {
                    detail.setStatusCode(errorNode.get("statusCode").asText());
                } else if (errorNode.has("errorCode")) {
                    detail.setStatusCode(errorNode.get("errorCode").asText());
                }

                // Set message
                if (errorNode.has("message")) {
                    detail.setMessage(errorNode.get("message").asText());
                }

                // Optional fields array
                if (errorNode.has("fields") && errorNode.get("fields").isArray()) {
                    List<String> fields = new ArrayList<>();
                    for (JsonNode fieldNode : errorNode.get("fields")) {
                        fields.add(fieldNode.asText());
                    }
                    detail.setFields(fields);
                }

                errorDetails.add(detail);
            }
        }
        return errorDetails;
    }
}
