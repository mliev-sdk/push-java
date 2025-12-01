package com.cnb.push.example;

import com.cnb.push.MessagePushClient;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.SendMessageResponse;
import com.cnb.push.response.TaskStatusResponse;

/**
 * Quick start example for Message Push SDK
 */
public class QuickStartExample {
    
    public static void main(String[] args) {
        // Create client with your credentials
        MessagePushClient client = new MessagePushClient(
            "https://your-api-domain.com",  // Replace with your API base URL
            "your_app_id",                  // Replace with your app ID
            "your_app_secret"               // Replace with your app secret
        );
        
        try {
            // Example 1: Send a verification code SMS
            System.out.println("=== Example 1: Send Verification Code ===");
            sendVerificationCode(client);
            
            // Example 2: Send and query task status
            System.out.println("\n=== Example 2: Send and Query Status ===");
            sendAndQuery(client);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the client to release resources
            client.close();
        }
    }
    
    /**
     * Example: Send a verification code SMS
     */
    private static void sendVerificationCode(MessagePushClient client) {
        SendMessageRequest request = SendMessageRequest.builder()
            .channelId(1)                          // Channel ID (configured in backend)
            .receiver("13800138000")               // Phone number
            .templateParam("code", "123456")       // Verification code
            .templateParam("time", "5")            // Expiry time in minutes
            .signatureName("YourCompany")          // SMS signature
            .build();
        
        SendMessageResponse response = client.sendMessage(request);
        
        System.out.println("Message sent successfully!");
        System.out.println("Task ID: " + response.getTaskId());
        System.out.println("Status: " + response.getStatus());
        System.out.println("Created At: " + response.getCreatedAt());
    }
    
    /**
     * Example: Send message and query its status
     */
    private static void sendAndQuery(MessagePushClient client) throws InterruptedException {
        // Send message
        SendMessageRequest request = SendMessageRequest.builder()
            .channelId(1)
            .receiver("13800138000")
            .templateParam("code", "654321")
            .templateParam("time", "5")            // Add required template parameter
            .build();
        
        SendMessageResponse sendResponse = client.sendMessage(request);
        String taskId = sendResponse.getTaskId();
        
        System.out.println("Message sent, Task ID: " + taskId);
        
        // Wait a moment for the message to be processed
        Thread.sleep(2000);
        
        // Query task status
        TaskStatusResponse statusResponse = client.queryTask(taskId);
        
        System.out.println("Task Status: " + statusResponse.getStatus());
        System.out.println("Message Type: " + statusResponse.getMessageType());
        System.out.println("Receiver: " + statusResponse.getReceiver());
        System.out.println("Retry Count: " + statusResponse.getRetryCount());
        
        if (statusResponse.getCallbackStatus() != null) {
            System.out.println("Callback Status: " + statusResponse.getCallbackStatus());
        }
    }
}

