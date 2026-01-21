package com.sample.integration.batch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final ITSMRequestBatchJob batchJob;

    public StartupRunner(ITSMRequestBatchJob batchJob) {
        this.batchJob = batchJob;
    }

    @Override
    public void run(String... args) {
        batchJob.syncUnsyncedRequests(); // trigger immediately at startup
    }
}

