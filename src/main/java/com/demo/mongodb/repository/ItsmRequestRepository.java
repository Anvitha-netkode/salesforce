package com.demo.mongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.demo.mongodb.entity.ItsmRequest;

public interface ItsmRequestRepository extends MongoRepository<ItsmRequest, String> {
}
