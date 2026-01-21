//package com.sample.integration.config;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import com.sample.integration.dto.SalesforceRequestDTO;
//import com.sample.integration.dto.SalesforceResponse;
//import com.sample.integration.model.ITSMRequest;
//import com.sample.integration.repository.ITSMRequestRepository;
//import com.sample.integration.service.SalesforceService;
//
//@Component
//public class ITSMProcessor {
//
//    @Autowired
//    private ITSMRequestRepository mongoRepo;
//
//    @Autowired
//    private SalesforceService salesforceService;
//
//    @Scheduled(cron = "0 */5 * * * *") // every 5 minutes
//    public void processRequests() {
////        List<ITSMRequest> pending = mongoRepo.findByProcessedFalseAndAttemptsLessThan(3);
//        List<ITSMRequest> requests = mongoRepo.findAll();
//
//        for (ITSMRequest req : requests) {
////            req.setAttempts(req.getAttempts() + 1);
//
//            SalesforceRequestDTO dto = new SalesforceRequestDTO();
//            dto.setDescription(req.getDescription());
//            dto.setStatus(req.getStatus());
//            dto.setCategory(req.getCategory());
//            dto.setDueDate(req.getDueDate());
//
//            SalesforceResponse response = salesforceService.createRequestInSalesforce(dto);
//
//            if (response.isSuccess()) {
////                req.setProcessed(true);
//                req.setSalesforceId(response.getId());
//                req.setErrorMessage(null);
//            } else {
//                req.setErrorMessage(response.getErrorMessage());
//            }
//
//            mongoRepo.save(req);
//        }
//    }
//}
//
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.data.mongodb.core.MongoTemplate;
////import org.springframework.scheduling.annotation.Scheduled;
////import org.springframework.stereotype.Component;
////
////import java.time.Instant;
////import java.util.HashMap;
////import java.util.List;
////import java.util.Map;
////
////@Component
////public class ITSMProcessor {
////
////    @Autowired
////    private ITSMRequestRepository mongoRepo;
////
////    @Autowired
////    private ITSMRequestDLQRepository dlqRepo;
////
////    @Autowired
////    private SalesforceService salesforceService;
////
////    @Autowired
////    private MongoTemplate mongoTemplate;
////
////    @Scheduled(cron = "${itsm.cron:0 */5 * * * *}") // default every 5 minutes
////    public void processRequests() {
////        List<ITSMRequest> pending = mongoRepo.findByProcessedFalseAndAttemptsLessThan(3);
////
////        for (ITSMRequest req : pending) {
////            req.setAttempts(req.getAttempts() + 1);
////
////            // Map Mongo → Salesforce DTO
////            SalesforceRequestDTO dto = new SalesforceRequestDTO();
////            dto.setRequestName(req.getRequestName());
////            dto.setDescription(req.getDescription());
////            dto.setStatus(req.getStatus());
////            dto.setCategory(req.getCategory());
////            dto.setDueDate(req.getDueDate());
////
////            SalesforceResponse response = salesforceService.createRequestInSalesforce(dto);
////
////            if (response.isSuccess()) {
////                req.setProcessed(true);
////                req.setSalesforceId(response.getId());
////                req.setErrorMessage(null);
////                mongoRepo.save(req);
////                continue;
////            }
////
////            // Failure path
////            req.setErrorMessage(response.getErrorMessage());
////
////            if (req.getAttempts() >= 3) {
////                // Move to DLQ
////                ITSMRequestDLQ dlq = new ITSMRequestDLQ();
////                dlq.setId(req.getId()); // preserve id for traceability
////                dlq.setOriginalCollection("itsm_requests");
////                dlq.setAttempts(req.getAttempts());
////                dlq.setLastError(req.getErrorMessage());
////                dlq.setMovedAt(Instant.now());
////                dlq.setSalesforceId(req.getSalesforceId());
////
////                // Take a snapshot of important fields for easy triage
////                Map<String, Object> snapshot = new HashMap<>();
////                snapshot.put("ITSM_Request_Name", req.getRequestName());
////                snapshot.put("Description", req.getDescription());
////                snapshot.put("Status", req.getStatus());
////                snapshot.put("Category", req.getCategory());
////                snapshot.put("Due_Date", req.getDueDate());
////                dlq.setPayloadSnapshot(snapshot);
////
////                dlqRepo.save(dlq);
////                mongoRepo.deleteById(req.getId());
////            } else {
////                // Persist updated attempts + error
////                mongoRepo.save(req);
////            }
////        }
////    }
////}
//
////in repo
////List<ITSMRequest> findTop200ByProcessedFalseAndAttemptsLessThanOrderByIdAsc(int maxAttempts);
//
