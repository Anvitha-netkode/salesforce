package com.sample.integration.dto;

import java.util.List;

import com.sample.integration.model.ErrorDetail;

public class SalesforceResponse {
    private String id;
    private boolean success;
    private List<ErrorDetail> errors;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public List<ErrorDetail> getErrors() { return errors; }
    public void setErrors(List<ErrorDetail> errors) { this.errors = errors; }
}
