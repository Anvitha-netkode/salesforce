package com.demo.mongodb.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.mongodb.entity.ItsmRequest;
import com.demo.mongodb.service.ItsmRequestService;

import jakarta.validation.Valid;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/requests")
@Validated
public class ItsmRequestController {

    private final ItsmRequestService service;

    public ItsmRequestController(ItsmRequestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ItsmRequest> createRequest(@Valid @RequestBody ItsmRequest request) {
        return ResponseEntity.ok(service.createRequest(request));
    }

    @GetMapping
    public ResponseEntity<List<ItsmRequest>> getAllRequests() {
        return ResponseEntity.ok(service.getAllRequests());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ItsmRequest> updateRequest(@PathVariable String id, @RequestBody ItsmRequest updatedFields) {
        return ResponseEntity.ok(service.updateRequest(id, updatedFields));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/category/{category}")
    public ResponseEntity<String> deleteByCategory(@PathVariable String category) {
        int deletedCount = service.deleteByCategory(category);
        return ResponseEntity.ok("Deleted " + deletedCount + " requests with category: " + category);
    }
}

//is it compulsory to add validated annotation what is that along with the valid

