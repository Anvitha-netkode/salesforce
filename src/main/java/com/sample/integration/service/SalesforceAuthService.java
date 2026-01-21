package com.sample.integration.service;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.sample.integration.dto.SalesforceTokenResponse;

@Service
public class SalesforceAuthService {
	
	private final RestTemplate restTemplate;
	
	@Value("${salesforce.token.url}")
	private String tokenUrl;
	@Value("${salesforce.client.id}")
	private String clientId;
	@Value("${salesforce.client.secret}")
	private String clientSecret;
	@Value("${salesforce.username}")
	private String username;
	@Value("${salesforce.password}")
	private String password;
	
	public SalesforceAuthService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public SalesforceTokenResponse authenticate() {
		//linkedHasMap or his
		MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
		body.add("grant_type", "password");
		body.add("client_id", clientId);
		body.add("client_secret", clientSecret);
		body.add("username", username);
		body.add("password", password);
 
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
 
		HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);
 
		try {
			URI uri = UriComponentsBuilder.fromUriString(tokenUrl).build().toUri();
			
			ResponseEntity<SalesforceTokenResponse> response = restTemplate.exchange(uri, HttpMethod.POST, request, SalesforceTokenResponse.class);
			return response.getBody();
		} catch (HttpClientErrorException e) {
			System.out.println("Salesforce error: " + e.getResponseBodyAsString());
			throw new RuntimeException(
					"Salesforce auth failed: " + e.getStatusCode() + " " + e.getResponseBodyAsString(), e);
		}

	}

}
