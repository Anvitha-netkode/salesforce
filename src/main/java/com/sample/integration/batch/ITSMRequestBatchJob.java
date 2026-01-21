package com.sample.integration.batch;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.sample.integration.model.ITSMRequest;
import com.sample.integration.repository.ITSMRequestRepository;
import com.sample.integration.service.SalesforceService;

@Component
public class ITSMRequestBatchJob {
	
	private static final Logger logger = LoggerFactory.getLogger(ITSMRequestBatchJob.class);

    private final ITSMRequestRepository itsmRequestRepository;
    private final SalesforceService salesforceService;

    public ITSMRequestBatchJob(ITSMRequestRepository itsmRequestRepository,
                               SalesforceService salesforceService) {
        this.itsmRequestRepository = itsmRequestRepository;
        this.salesforceService = salesforceService;
    }

//    /**
//     * Run every 5 minutes → cron = "0 */5 * * * *"
//     * Format: second minute hour day month day-of-week
//     */
    @Scheduled(cron = "0 */2 * * * *")  
    @Transactional
    public void syncUnsyncedRequests() {
        List<ITSMRequest> unsyncedRequests = itsmRequestRepository.findBySuccessFalse();

        if (unsyncedRequests.isEmpty()) {
        	logger.info("No unsynced ITSM Requests found in MongoDB. Nothing to sync.");
            return;
        }
        logger.info("Founded unsynced ITSM Requests. Starting sync...", unsyncedRequests.size());

        int successCount = 0;
        int failureCount = 0;
        
        for (ITSMRequest request : unsyncedRequests) {
            try {
                salesforceService.createRequestInSalesforce(request);
                successCount++;
                logger.info("Successfully synced request ID: {}", request.getId());
            } catch (Exception e) {
            	failureCount++;
            	logger.error("Failed to sync request ID: {} | Error: {}", request.getId(), e.getMessage(), e);
            }
        }
    }
}
