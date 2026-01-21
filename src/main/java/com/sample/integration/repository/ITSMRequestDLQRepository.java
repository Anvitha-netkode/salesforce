package com.sample.integration.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sample.integration.model.ITSMRequestDLQ;

public interface ITSMRequestDLQRepository extends MongoRepository<ITSMRequestDLQ, String> { 
	
}
