package com.cnb.push;

import com.cnb.push.config.ClientConfig;
import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.BatchSendResponse;
import com.cnb.push.response.SendMessageResponse;
import com.cnb.push.response.TaskStatusResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

/**
 * Asynchronous Message Push Client
 */
public class MessagePushAsyncClient {
    
    private static final Logger logger = LoggerFactory.getLogger(MessagePushAsyncClient.class);
    
    private final MessagePushClient syncClient;
    private final ExecutorService executorService;
    private final ClientConfig config;
    
    /**
     * Create async client with base URL, app ID and app secret
     */
    public MessagePushAsyncClient(String baseUrl, String appId, String appSecret) {
        this(new ClientConfig(baseUrl, appId, appSecret));
    }
    
    /**
     * Create async client with configuration
     */
    public MessagePushAsyncClient(ClientConfig config) {
        this.config = config;
        this.syncClient = new MessagePushClient(config);
        this.executorService = config.getExecutorService();
    }
    
    /**
     * Send a single message asynchronously
     * 
     * @param request Send message request
     * @return CompletableFuture with send message response
     */
    public CompletableFuture<SendMessageResponse> sendMessage(SendMessageRequest request) {
        logger.debug("Submitting async send message task for receiver: {}", request.getReceiver());
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                return syncClient.sendMessage(request);
            } catch (Exception e) {
                logger.error("Async send message failed for receiver: {}", request.getReceiver(), e);
                throw e;
            }
        }, executorService);
    }
    
    /**
     * Send a single message asynchronously with callback
     * 
     * @param request Send message request
     * @param callback Callback to handle response or error
     */
    public void sendMessage(SendMessageRequest request, AsyncCallback<SendMessageResponse> callback) {
        logger.debug("Submitting async send message task with callback for receiver: {}", request.getReceiver());
        
        sendMessage(request)
            .thenAccept(response -> {
                try {
                    callback.onSuccess(response);
                } catch (Exception e) {
                    logger.error("Callback onSuccess failed", e);
                }
            })
            .exceptionally(throwable -> {
                try {
                    callback.onFailure(throwable);
                } catch (Exception e) {
                    logger.error("Callback onFailure failed", e);
                }
                return null;
            });
    }
    
    /**
     * Send batch messages asynchronously
     * 
     * @param request Batch send request
     * @return CompletableFuture with batch send response
     */
    public CompletableFuture<BatchSendResponse> sendBatch(BatchSendRequest request) {
        logger.debug("Submitting async batch send task for {} receivers", request.getReceivers().size());
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                return syncClient.sendBatch(request);
            } catch (Exception e) {
                logger.error("Async batch send failed for {} receivers", request.getReceivers().size(), e);
                throw e;
            }
        }, executorService);
    }
    
    /**
     * Send batch messages asynchronously with callback
     * 
     * @param request Batch send request
     * @param callback Callback to handle response or error
     */
    public void sendBatch(BatchSendRequest request, AsyncCallback<BatchSendResponse> callback) {
        logger.debug("Submitting async batch send task with callback for {} receivers", request.getReceivers().size());
        
        sendBatch(request)
            .thenAccept(response -> {
                try {
                    callback.onSuccess(response);
                } catch (Exception e) {
                    logger.error("Callback onSuccess failed", e);
                }
            })
            .exceptionally(throwable -> {
                try {
                    callback.onFailure(throwable);
                } catch (Exception e) {
                    logger.error("Callback onFailure failed", e);
                }
                return null;
            });
    }
    
    /**
     * Query task status asynchronously
     * 
     * @param taskId Task ID
     * @return CompletableFuture with task status response
     */
    public CompletableFuture<TaskStatusResponse> queryTask(String taskId) {
        logger.debug("Submitting async query task for taskId: {}", taskId);
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                return syncClient.queryTask(taskId);
            } catch (Exception e) {
                logger.error("Async query task failed for taskId: {}", taskId, e);
                throw e;
            }
        }, executorService);
    }
    
    /**
     * Query task status asynchronously with callback
     * 
     * @param taskId Task ID
     * @param callback Callback to handle response or error
     */
    public void queryTask(String taskId, AsyncCallback<TaskStatusResponse> callback) {
        logger.debug("Submitting async query task with callback for taskId: {}", taskId);
        
        queryTask(taskId)
            .thenAccept(response -> {
                try {
                    callback.onSuccess(response);
                } catch (Exception e) {
                    logger.error("Callback onSuccess failed", e);
                }
            })
            .exceptionally(throwable -> {
                try {
                    callback.onFailure(throwable);
                } catch (Exception e) {
                    logger.error("Callback onFailure failed", e);
                }
                return null;
            });
    }
    
    /**
     * Shutdown async client and release resources
     */
    public void shutdown() {
        logger.info("Shutting down async client");
        if (syncClient != null) {
            syncClient.close();
        }
        if (config != null) {
            config.shutdown();
        }
    }
    
    /**
     * Callback interface for async operations
     */
    public interface AsyncCallback<T> {
        /**
         * Called when operation succeeds
         */
        void onSuccess(T result);
        
        /**
         * Called when operation fails
         */
        void onFailure(Throwable throwable);
    }
}

