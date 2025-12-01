package com.cnb.push.response;

import com.google.gson.annotations.SerializedName;

/**
 * Response for task status query
 */
public class TaskStatusResponse {
    
    @SerializedName("id")
    private Long id;
    
    @SerializedName("task_id")
    private String taskId;
    
    @SerializedName("app_id")
    private String appId;
    
    @SerializedName("channel_id")
    private Integer channelId;
    
    @SerializedName("message_type")
    private String messageType;
    
    @SerializedName("receiver")
    private String receiver;
    
    @SerializedName("content")
    private String content;
    
    @SerializedName("status")
    private String status;
    
    @SerializedName("callback_status")
    private String callbackStatus;
    
    @SerializedName("retry_count")
    private Integer retryCount;
    
    @SerializedName("max_retry")
    private Integer maxRetry;
    
    @SerializedName("created_at")
    private String createdAt;
    
    @SerializedName("updated_at")
    private String updatedAt;
    
    public TaskStatusResponse() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTaskId() {
        return taskId;
    }
    
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    
    public String getAppId() {
        return appId;
    }
    
    public void setAppId(String appId) {
        this.appId = appId;
    }
    
    public Integer getChannelId() {
        return channelId;
    }
    
    public void setChannelId(Integer channelId) {
        this.channelId = channelId;
    }
    
    public String getMessageType() {
        return messageType;
    }
    
    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }
    
    public String getReceiver() {
        return receiver;
    }
    
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getCallbackStatus() {
        return callbackStatus;
    }
    
    public void setCallbackStatus(String callbackStatus) {
        this.callbackStatus = callbackStatus;
    }
    
    public Integer getRetryCount() {
        return retryCount;
    }
    
    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }
    
    public Integer getMaxRetry() {
        return maxRetry;
    }
    
    public void setMaxRetry(Integer maxRetry) {
        this.maxRetry = maxRetry;
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
    
    public String getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "TaskStatusResponse{" +
                "id=" + id +
                ", taskId='" + taskId + '\'' +
                ", appId='" + appId + '\'' +
                ", channelId=" + channelId +
                ", messageType='" + messageType + '\'' +
                ", receiver='" + receiver + '\'' +
                ", content='" + content + '\'' +
                ", status='" + status + '\'' +
                ", callbackStatus='" + callbackStatus + '\'' +
                ", retryCount=" + retryCount +
                ", maxRetry=" + maxRetry +
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }
}

