package com.demo.mongodb.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.demo.mongodb.entity.ItsmRequest;
import com.demo.mongodb.exception.ResourceNotFoundException;
import com.demo.mongodb.repository.ItsmRequestRepository;

@Service
public class ItsmRequestService {

    private final ItsmRequestRepository repository;

    public ItsmRequestService(ItsmRequestRepository repository) {
        this.repository = repository;
    }

    // Create
    public ItsmRequest createRequest(ItsmRequest request) {
        return repository.save(request);
    }

    // Read all
    public List<ItsmRequest> getAllRequests() {
        return repository.findAll();
    }

    // Update by ID (partial update)
    public ItsmRequest updateRequest(String id, ItsmRequest updatedFields) {
        ItsmRequest existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with id " + id));

        if (updatedFields.getDescription() != null) {
            existing.setDescription(updatedFields.getDescription());
        }
        if (updatedFields.getStatus() != null) {
            existing.setStatus(updatedFields.getStatus());
        }
        if (updatedFields.getCategory() != null) {
            existing.setCategory(updatedFields.getCategory());
        }
        if (updatedFields.getDueDate() != null) {
            existing.setDueDate(updatedFields.getDueDate());
        }

        return repository.save(existing);
    }

    // Delete by ID
    public void deleteById(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Request not found with id " + id);
        }
        repository.deleteById(id);
    }

    // Delete by Category
    public int deleteByCategory(String category) {
        List<ItsmRequest> requests = repository.findAll()
                .stream()
                .filter(req -> req.getCategory() != null && req.getCategory().equalsIgnoreCase(category))
                .toList();

        if (requests.isEmpty()) {
            throw new ResourceNotFoundException("No requests found with category " + category);
        }

        repository.deleteAll(requests);
        return requests.size();
    }

}
