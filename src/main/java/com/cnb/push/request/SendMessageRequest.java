package com.cnb.push.request;

import com.google.gson.annotations.SerializedName;

import java.util.HashMap;
import java.util.Map;

/**
 * Request for sending a single message
 */
public class SendMessageRequest {
    
    @SerializedName("channel_id")
    private Integer channelId;
    
    @SerializedName("receiver")
    private String receiver;
    
    @SerializedName("template_params")
    private Map<String, Object> templateParams;
    
    @SerializedName("signature_name")
    private String signatureName;
    
    @SerializedName("scheduled_at")
    private String scheduledAt;
    
    public SendMessageRequest() {
    }
    
    public SendMessageRequest(Integer channelId, String receiver) {
        this.channelId = channelId;
        this.receiver = receiver;
    }
    
    public Integer getChannelId() {
        return channelId;
    }
    
    public void setChannelId(Integer channelId) {
        this.channelId = channelId;
    }
    
    public String getReceiver() {
        return receiver;
    }
    
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    
    public Map<String, Object> getTemplateParams() {
        return templateParams;
    }
    
    public void setTemplateParams(Map<String, Object> templateParams) {
        this.templateParams = templateParams;
    }
    
    public String getSignatureName() {
        return signatureName;
    }
    
    public void setSignatureName(String signatureName) {
        this.signatureName = signatureName;
    }
    
    public String getScheduledAt() {
        return scheduledAt;
    }
    
    public void setScheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private Integer channelId;
        private String receiver;
        private Map<String, Object> templateParams;
        private String signatureName;
        private String scheduledAt;
        
        public Builder channelId(Integer channelId) {
            this.channelId = channelId;
            return this;
        }
        
        public Builder receiver(String receiver) {
            this.receiver = receiver;
            return this;
        }
        
        public Builder templateParams(Map<String, Object> templateParams) {
            this.templateParams = templateParams;
            return this;
        }
        
        public Builder templateParam(String key, Object value) {
            if (this.templateParams == null) {
                this.templateParams = new HashMap<String, Object>();
            }
            this.templateParams.put(key, value);
            return this;
        }
        
        public Builder signatureName(String signatureName) {
            this.signatureName = signatureName;
            return this;
        }
        
        public Builder scheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        
        public SendMessageRequest build() {
            SendMessageRequest request = new SendMessageRequest();
            request.setChannelId(channelId);
            request.setReceiver(receiver);
            request.setTemplateParams(templateParams);
            request.setSignatureName(signatureName);
            request.setScheduledAt(scheduledAt);
            return request;
        }
    }
}

