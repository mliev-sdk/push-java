package com.cnb.push;

import com.cnb.push.auth.SignatureGenerator;
import com.cnb.push.config.ClientConfig;
import com.cnb.push.exception.ApiException;
import com.cnb.push.http.DefaultHttpClient;
import com.cnb.push.http.HttpClient;
import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.ApiResponse;
import com.cnb.push.response.BatchSendResponse;
import com.cnb.push.response.SendMessageResponse;
import com.cnb.push.response.TaskStatusResponse;
import com.cnb.push.util.JsonUtil;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Synchronous Message Push Client
 */
public class MessagePushClient {
    
    private static final Logger logger = LoggerFactory.getLogger(MessagePushClient.class);
    
    private static final String API_SEND_MESSAGE = "/api/v1/messages";
    private static final String API_BATCH_SEND = "/api/v1/messages/batch";
    private static final String API_QUERY_TASK = "/api/v1/messages/%s";
    
    private final ClientConfig config;
    private final SignatureGenerator signatureGenerator;
    private final HttpClient httpClient;
    
    /**
     * Create client with base URL, app ID and app secret
     */
    public MessagePushClient(String baseUrl, String appId, String appSecret) {
        this(new ClientConfig(baseUrl, appId, appSecret));
    }
    
    /**
     * Create client with configuration
     */
    public MessagePushClient(ClientConfig config) {
        this.config = config;
        this.signatureGenerator = new SignatureGenerator(config.getAppSecret());
        this.httpClient = new DefaultHttpClient(config);
    }
    
    /**
     * Send a single message
     * 
     * @param request Send message request
     * @return Send message response
     */
    public SendMessageResponse sendMessage(SendMessageRequest request) {
        logger.info("Sending message to receiver: {}, channelId: {}", 
                request.getReceiver(), request.getChannelId());
        
        ApiResponse<SendMessageResponse> response = post(
                API_SEND_MESSAGE,
                request,
                new TypeToken<ApiResponse<SendMessageResponse>>(){}.getType()
        );
        
        if (!response.isSuccess()) {
            throw new ApiException(response.getCode(), response.getMessage());
        }
        
        logger.info("Message sent successfully, taskId: {}", response.getData().getTaskId());
        return response.getData();
    }
    
    /**
     * Send batch messages
     * 
     * @param request Batch send request
     * @return Batch send response
     */
    public BatchSendResponse sendBatch(BatchSendRequest request) {
        logger.info("Sending batch messages to {} receivers, channelId: {}", 
                request.getReceivers().size(), request.getChannelId());
        
        ApiResponse<BatchSendResponse> response = post(
                API_BATCH_SEND,
                request,
                new TypeToken<ApiResponse<BatchSendResponse>>(){}.getType()
        );
        
        if (!response.isSuccess()) {
            throw new ApiException(response.getCode(), response.getMessage());
        }
        
        logger.info("Batch messages sent successfully, batchId: {}, successCount: {}/{}", 
                response.getData().getBatchId(), 
                response.getData().getSuccessCount(),
                response.getData().getTotalCount());
        return response.getData();
    }
    
    /**
     * Query task status by task ID
     * 
     * @param taskId Task ID
     * @return Task status response
     */
    public TaskStatusResponse queryTask(String taskId) {
        logger.info("Querying task status for taskId: {}", taskId);
        
        String path = String.format(API_QUERY_TASK, taskId);
        ApiResponse<TaskStatusResponse> response = get(
                path,
                new TypeToken<ApiResponse<TaskStatusResponse>>(){}.getType()
        );
        
        if (!response.isSuccess()) {
            throw new ApiException(response.getCode(), response.getMessage());
        }
        
        logger.info("Task status retrieved, taskId: {}, status: {}", 
                taskId, response.getData().getStatus());
        return response.getData();
    }
    
    /**
     * Execute POST request
     */
    private <T> T post(String path, Object requestBody, Type responseType) {
        String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
        String nonce = UUID.randomUUID().toString();
        
        // Build request body
        String body = JsonUtil.toJson(requestBody);
        
        // Generate signature from JSON string (preserves number types)
        String signature = signatureGenerator.generateFromJson("POST", path, body, timestamp, nonce);
        
        // Build headers
        Map<String, String> headers = buildHeaders(timestamp, nonce, signature);
        
        // Execute request
        String url = config.getBaseUrl() + path;
        String responseBody = httpClient.post(url, headers, body);
        
        // Parse response
        return JsonUtil.fromJson(responseBody, responseType);
    }
    
    /**
     * Execute GET request
     */
    private <T> T get(String path, Type responseType) {
        String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
        String nonce = UUID.randomUUID().toString();
        
        // Generate signature (no body for GET)
        String signature = signatureGenerator.generate("GET", path, timestamp, nonce);
        
        // Build headers
        Map<String, String> headers = buildHeaders(timestamp, nonce, signature);
        
        // Execute request
        String url = config.getBaseUrl() + path;
        String responseBody = httpClient.get(url, headers);
        
        // Parse response
        return JsonUtil.fromJson(responseBody, responseType);
    }
    
    /**
     * Build request headers
     */
    private Map<String, String> buildHeaders(String timestamp, String nonce, String signature) {
        Map<String, String> headers = new HashMap<String, String>();
        headers.put("Content-Type", "application/json");
        headers.put("X-App-Id", config.getAppId());
        headers.put("X-Timestamp", timestamp);
        headers.put("X-Nonce", nonce);
        headers.put("X-Signature", signature);
        return headers;
    }
    
    /**
     * Close client and release resources
     */
    public void close() {
        if (httpClient != null) {
            httpClient.close();
        }
    }
}

