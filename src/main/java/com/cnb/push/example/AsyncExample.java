package com.cnb.push.example;

import com.cnb.push.MessagePushAsyncClient;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.SendMessageResponse;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;

/**
 * Example: Asynchronous message sending
 */
public class AsyncExample {
    
    public static void main(String[] args) {
        // Create async client with your credentials
        MessagePushAsyncClient asyncClient = new MessagePushAsyncClient(
            "https://your-api-domain.com",  // Replace with your API base URL
            "your_app_id",                  // Replace with your app ID
            "your_app_secret"               // Replace with your app secret
        );
        
        try {
            // Example 1: Using CompletableFuture
            System.out.println("=== Example 1: Using CompletableFuture ===");
            usingCompletableFuture(asyncClient);
            
            // Example 2: Using Callback
            System.out.println("\n=== Example 2: Using Callback ===");
            usingCallback(asyncClient);
            
            // Example 3: Parallel async calls
            System.out.println("\n=== Example 3: Parallel Async Calls ===");
            parallelAsyncCalls(asyncClient);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            asyncClient.shutdown();
        }
    }
    
    /**
     * Example 1: Using CompletableFuture
     */
    private static void usingCompletableFuture(MessagePushAsyncClient client) {
        SendMessageRequest request = SendMessageRequest.builder()
            .channelId(1)
            .receiver("13800138000")
            .templateParam("code", "123456")
            .templateParam("time", "5")
            .signatureName("YourCompany")
            .build();
        
        CompletableFuture<SendMessageResponse> future = client.sendMessage(request);
        
        // Chain operations
        // Query status asynchronously
        future
            .thenApply(response -> {
                System.out.println("Message sent! Task ID: " + response.getTaskId());
                return response.getTaskId();
            })
            .thenCompose(client::queryTask)
            .thenAccept(status -> {
                System.out.println("Task status: " + status.getStatus());
            })
            .exceptionally(throwable -> {
                System.err.println("Error occurred: " + throwable.getMessage());
                return null;
            })
            .join(); // Wait for completion
    }
    
    /**
     * Example 2: Using Callback interface
     */
    private static void usingCallback(MessagePushAsyncClient client) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        
        SendMessageRequest request = SendMessageRequest.builder()
            .channelId(1)
            .receiver("13800138001")
            .templateParam("code", "654321")
            .templateParam("time", "5")
            .signatureName("YourCompany")
            .build();
        
        client.sendMessage(request, new MessagePushAsyncClient.AsyncCallback<SendMessageResponse>() {
            @Override
            public void onSuccess(SendMessageResponse result) {
                System.out.println("Callback: Message sent successfully!");
                System.out.println("Callback: Task ID = " + result.getTaskId());
                latch.countDown();
            }
            
            @Override
            public void onFailure(Throwable throwable) {
                System.err.println("Callback: Failed to send message");
                System.err.println("Callback: Error = " + throwable.getMessage());
                latch.countDown();
            }
        });
        
        // Wait for callback to complete
        latch.await();
        System.out.println("Callback completed");
    }
    
    /**
     * Example 3: Multiple parallel async calls
     */
    private static void parallelAsyncCalls(MessagePushAsyncClient client) {
        // Send 5 messages in parallel
        CompletableFuture<?>[] futures = new CompletableFuture[5];
        
        for (int i = 0; i < 5; i++) {
            final int index = i;
            SendMessageRequest request = SendMessageRequest.builder()
                .channelId(1)
                .receiver("1380013800" + i)
                .templateParam("code", String.valueOf(100000 + i))
                .templateParam("time", "5")
                .signatureName("YourCompany")
                .build();
            
            futures[i] = client.sendMessage(request)
                .thenAccept(response -> {
                    System.out.println("Message " + index + " sent: " + response.getTaskId());
                })
                .exceptionally(throwable -> {
                    System.err.println("Message " + index + " failed: " + throwable.getMessage());
                    return null;
                });
        }
        
        // Wait for all to complete
        CompletableFuture.allOf(futures).join();
        System.out.println("All parallel async calls completed");
    }
}

