package com.cnb.push.request;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request for sending batch messages
 */
public class BatchSendRequest {
    
    @SerializedName("channel_id")
    private Integer channelId;
    
    @SerializedName("receivers")
    private List<String> receivers;
    
    @SerializedName("template_params")
    private Map<String, Object> templateParams;
    
    @SerializedName("signature_name")
    private String signatureName;
    
    @SerializedName("scheduled_at")
    private String scheduledAt;
    
    public BatchSendRequest() {
    }
    
    public BatchSendRequest(Integer channelId, List<String> receivers) {
        this.channelId = channelId;
        this.receivers = receivers;
    }
    
    public Integer getChannelId() {
        return channelId;
    }
    
    public void setChannelId(Integer channelId) {
        this.channelId = channelId;
    }
    
    public List<String> getReceivers() {
        return receivers;
    }
    
    public void setReceivers(List<String> receivers) {
        this.receivers = receivers;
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
        private List<String> receivers;
        private Map<String, Object> templateParams;
        private String signatureName;
        private String scheduledAt;
        
        public Builder channelId(Integer channelId) {
            this.channelId = channelId;
            return this;
        }
        
        public Builder receivers(List<String> receivers) {
            this.receivers = receivers;
            return this;
        }
        
        public Builder addReceiver(String receiver) {
            if (this.receivers == null) {
                this.receivers = new ArrayList<String>();
            }
            this.receivers.add(receiver);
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
        
        public BatchSendRequest build() {
            BatchSendRequest request = new BatchSendRequest();
            request.setChannelId(channelId);
            request.setReceivers(receivers);
            request.setTemplateParams(templateParams);
            request.setSignatureName(signatureName);
            request.setScheduledAt(scheduledAt);
            return request;
        }
    }
}

