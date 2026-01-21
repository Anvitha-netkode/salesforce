package com.sample.integration.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sample.integration.model.ITSMRequest;

public interface ITSMRequestRepository extends MongoRepository<ITSMRequest, String> {
	List<ITSMRequest> findBySuccessFalse();
//	List<ITSMRequest> findByProcessedFalseAndAttemptsLessThan(int maxAttempts);
}
