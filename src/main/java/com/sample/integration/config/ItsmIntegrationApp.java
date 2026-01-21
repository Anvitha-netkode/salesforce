//package com.sample.integration.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//import com.sample.integration.dto.SalesforceRequestDTO;
//import com.sample.integration.repository.ITSMRequestRepository;
//import com.sample.integration.service.SalesforceService;
//
//@SpringBootApplication
//public class ItsmIntegrationApp implements CommandLineRunner {
//
//    @Autowired
//    private ITSMRequestRepository mongoRepo;
//
//    @Autowired
//    private SalesforceService salesforceService;
//
//    public static void main(String[] args) {
//        SpringApplication.run(ItsmIntegrationApp.class, args);
//    }
//
//    @Override
//    public void run(String... args) {
//        // Fetch all records from MongoDB
//        mongoRepo.findAll().forEach(mongoRequest -> {
//            // Map Mongo → Salesforce DTO
//            SalesforceRequestDTO sfDto = new SalesforceRequestDTO();            
//            sfDto.setDescription(mongoRequest.getDescription());
//            sfDto.setStatus(mongoRequest.getStatus());
//            sfDto.setCategory(mongoRequest.getCategory());
//            sfDto.setDueDate(mongoRequest.getDueDate());
//
//            // Send to Salesforce
//            salesforceService.createRequestInSalesforce(sfDto);
//        });
//    }
//}
//
