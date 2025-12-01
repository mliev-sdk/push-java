package com.cnb.push.response;

import com.google.gson.annotations.SerializedName;

/**
 * Response for batch message sending
 */
public class BatchSendResponse {
    
    @SerializedName("batch_id")
    private String batchId;
    
    @SerializedName("total_count")
    private Integer totalCount;
    
    @SerializedName("success_count")
    private Integer successCount;
    
    @SerializedName("failed_count")
    private Integer failedCount;
    
    @SerializedName("created_at")
    private String createdAt;
    
    public BatchSendResponse() {
    }
    
    public String getBatchId() {
        return batchId;
    }
    
    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
    
    public Integer getTotalCount() {
        return totalCount;
    }
    
    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
    
    public Integer getSuccessCount() {
        return successCount;
    }
    
    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }
    
    public Integer getFailedCount() {
        return failedCount;
    }
    
    public void setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "BatchSendResponse{" +
                "batchId='" + batchId + '\'' +
                ", totalCount=" + totalCount +
                ", successCount=" + successCount +
                ", failedCount=" + failedCount +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}

