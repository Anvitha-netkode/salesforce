package com.demo.mongodb.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Document(collection = "requests")
public class ItsmRequest {

    @Id
    private String id;
    
    @Field("Description")
    @NotBlank(message = "Description is required")
    private String description;

    @Field("Status")
    @NotBlank(message = "Status is required")
    private String status;

    @Field("Category")
    @NotBlank(message = "Category is required")
    private String category;

    @Field("Due_Date")
    @NotNull(message = "Due Date is required")
    private LocalDate dueDate;
    
    @Field("SalesforceId")
    private String salesforceId = "";
    
    @Field("Success")
    private boolean success=false;
    
    @Field("Errors")
    private List<ErrorDetail> errors = new ArrayList<>();
    
    @Field("SyncedAt")
    private LocalDateTime syncedAt = null;

    // Getters and Setters 
    public String getId() { return id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getSalesforceId() { return salesforceId; }
    public void setSalesforceId(String salesforceId) { this.salesforceId = salesforceId; }

    public boolean getSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public List<ErrorDetail> getErrors() { return errors; }
    public void setErrors(List<ErrorDetail> errors) { this.errors = errors; }

    public LocalDateTime getSyncedAt() { return syncedAt; }
    public void setSyncedAt(LocalDateTime syncedAt) { this.syncedAt = syncedAt; }
}
