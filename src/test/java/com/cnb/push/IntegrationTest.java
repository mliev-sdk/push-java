package com.cnb.push;

import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.BatchSendResponse;
import com.cnb.push.response.SendMessageResponse;
import com.cnb.push.response.TaskStatusResponse;
import org.junit.Ignore;
import org.junit.Test;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.*;

/**
 * Integration tests - require actual API endpoint
 * Mark with @Ignore by default, enable when testing against real endpoint
 */
public class IntegrationTest {
    
    // Update these with your actual credentials
    private static final String BASE_URL = "https://your-domain.com";
    private static final String APP_ID = "your_app_id";
    private static final String APP_SECRET = "your_app_secret";
    
    @Test
    @Ignore("Requires actual API endpoint")
    public void testSendMessageSync() {
        MessagePushClient client = new MessagePushClient(BASE_URL, APP_ID, APP_SECRET);
        
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .channelId(1)
                    .receiver("13800138000")
                    .templateParam("code", "123456")
                    .templateParam("expire_time", "5")
                    .signatureName("TestCompany")
                    .build();
            
            SendMessageResponse response = client.sendMessage(request);
            
            assertNotNull(response);
            assertNotNull(response.getTaskId());
            assertNotNull(response.getStatus());
            System.out.println("Task ID: " + response.getTaskId());
            System.out.println("Status: " + response.getStatus());
            
        } finally {
            client.close();
        }
    }
    
    @Test
    @Ignore("Requires actual API endpoint")
    public void testSendBatchSync() {
        MessagePushClient client = new MessagePushClient(BASE_URL, APP_ID, APP_SECRET);
        
        try {
            BatchSendRequest request = BatchSendRequest.builder()
                    .channelId(1)
                    .receivers(Arrays.asList("13800138000", "13800138001", "13800138002"))
                    .templateParam("content", "System maintenance notice")
                    .signatureName("TestCompany")
                    .build();
            
            BatchSendResponse response = client.sendBatch(request);
            
            assertNotNull(response);
            assertNotNull(response.getBatchId());
            assertTrue(response.getTotalCount() > 0);
            System.out.println("Batch ID: " + response.getBatchId());
            System.out.println("Success Count: " + response.getSuccessCount() + "/" + response.getTotalCount());
            
        } finally {
            client.close();
        }
    }
    
    @Test
    @Ignore("Requires actual API endpoint")
    public void testQueryTask() {
        MessagePushClient client = new MessagePushClient(BASE_URL, APP_ID, APP_SECRET);
        
        try {
            // First send a message
            SendMessageRequest request = SendMessageRequest.builder()
                    .channelId(1)
                    .receiver("13800138000")
                    .templateParam("code", "123456")
                    .build();
            
            SendMessageResponse sendResponse = client.sendMessage(request);
            String taskId = sendResponse.getTaskId();
            
            // Then query its status
            TaskStatusResponse statusResponse = client.queryTask(taskId);
            
            assertNotNull(statusResponse);
            assertEquals(taskId, statusResponse.getTaskId());
            assertNotNull(statusResponse.getStatus());
            System.out.println("Task Status: " + statusResponse.getStatus());
            System.out.println("Message Type: " + statusResponse.getMessageType());
            
        } finally {
            client.close();
        }
    }
    
    @Test
    @Ignore("Requires actual API endpoint")
    public void testSendMessageAsync() throws Exception {
        MessagePushAsyncClient client = new MessagePushAsyncClient(BASE_URL, APP_ID, APP_SECRET);
        
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .channelId(1)
                    .receiver("13800138000")
                    .templateParam("code", "123456")
                    .build();
            
            CompletableFuture<SendMessageResponse> future = client.sendMessage(request);
            
            SendMessageResponse response = future.get(10, TimeUnit.SECONDS);
            
            assertNotNull(response);
            assertNotNull(response.getTaskId());
            System.out.println("Async Task ID: " + response.getTaskId());
            
        } finally {
            client.shutdown();
        }
    }
    
    @Test
    @Ignore("Requires actual API endpoint")
    public void testSendMessageAsyncWithCallback() throws Exception {
        MessagePushAsyncClient client = new MessagePushAsyncClient(BASE_URL, APP_ID, APP_SECRET);
        
        try {
            CountDownLatch latch = new CountDownLatch(1);
            
            SendMessageRequest request = SendMessageRequest.builder()
                    .channelId(1)
                    .receiver("13800138000")
                    .templateParam("code", "123456")
                    .build();
            
            client.sendMessage(request, new MessagePushAsyncClient.AsyncCallback<SendMessageResponse>() {
                @Override
                public void onSuccess(SendMessageResponse result) {
                    System.out.println("Callback success: " + result.getTaskId());
                    assertNotNull(result.getTaskId());
                    latch.countDown();
                }
                
                @Override
                public void onFailure(Throwable throwable) {
                    System.err.println("Callback failure: " + throwable.getMessage());
                    fail("Should not fail");
                    latch.countDown();
                }
            });
            
            assertTrue("Callback should complete within 10 seconds", 
                    latch.await(10, TimeUnit.SECONDS));
            
        } finally {
            client.shutdown();
        }
    }
}

