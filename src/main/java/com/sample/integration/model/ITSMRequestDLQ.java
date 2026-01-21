package com.sample.integration.model;

//dead-letter-queue

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Document(collection = "itsm_requests_dlq")
public class ITSMRequestDLQ {
    @Id
    private String id;                 // keep original _id for traceability (copy from source)
    private String originalCollection; // "itsm_requests"
    private int attempts;              // final attempts count (e.g., 3)
    private String lastError;          // last error message from SF
    private Instant movedAt;           // when moved to DLQ
    private String salesforceId;       // if any partial success/created then error later
    private Map<String, Object> payloadSnapshot; // snapshot of the source doc fields
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getOriginalCollection() {
		return originalCollection;
	}
	public void setOriginalCollection(String originalCollection) {
		this.originalCollection = originalCollection;
	}
	public int getAttempts() {
		return attempts;
	}
	public void setAttempts(int attempts) {
		this.attempts = attempts;
	}
	public String getLastError() {
		return lastError;
	}
	public void setLastError(String lastError) {
		this.lastError = lastError;
	}
	public Instant getMovedAt() {
		return movedAt;
	}
	public void setMovedAt(Instant movedAt) {
		this.movedAt = movedAt;
	}
	public String getSalesforceId() {
		return salesforceId;
	}
	public void setSalesforceId(String salesforceId) {
		this.salesforceId = salesforceId;
	}
	public Map<String, Object> getPayloadSnapshot() {
		return payloadSnapshot;
	}
	public void setPayloadSnapshot(Map<String, Object> payloadSnapshot) {
		this.payloadSnapshot = payloadSnapshot;
	}
}
