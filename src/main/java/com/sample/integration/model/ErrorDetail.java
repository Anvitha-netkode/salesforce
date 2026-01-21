package com.sample.integration.model;

import java.util.List;

public class ErrorDetail {
    private String statusCode;
    private String message;
    private List<String> fields; // Optional, if Salesforce provides field-level errors

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getFields() {
        return fields;
    }

    public void setFields(List<String> fields) {
        this.fields = fields;
    }
}
