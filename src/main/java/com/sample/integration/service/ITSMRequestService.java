package com.sample.integration.service;

//import java.time.LocalDateTime;
import java.util.List;

//import com.sample.integration.dto.SalesforceResponse;
//import com.sample.integration.exception.ResourceNotFoundException;
import com.sample.integration.model.ITSMRequest;
import com.sample.integration.repository.ITSMRequestRepository;

public class ITSMRequestService {
	
	private ITSMRequestRepository iTSMRequestRepository;
	
	public List<ITSMRequest> getAllRequests() {
        return iTSMRequestRepository.findAll();
    }
}

//public ITSMRequest updateWithSalesforceResponse(String requestId, SalesforceResponse response) {
//	ITSMRequest existing = iTSMRequestRepository.findById(requestId)
//            .orElseThrow(() -> new ResourceNotFoundException("Request not found with id " + requestId));
//
//    existing.setSalesforceId(response.getId());
//    existing.setSuccess(response.isSuccess());
//    existing.setErrors(response.getErrors());
//    existing.setSyncedAt(LocalDateTime.now());
//
//    return iTSMRequestRepository.save(existing);
//}