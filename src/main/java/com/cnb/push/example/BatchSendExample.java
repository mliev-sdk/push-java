package com.cnb.push.example;

import com.cnb.push.MessagePushClient;
import com.cnb.push.config.ClientConfig;
import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.response.BatchSendResponse;

import java.util.Arrays;

/**
 * Example: Batch send messages to multiple receivers
 */
public class BatchSendExample {
    
    public static void main(String[] args) {
        // Create client with custom configuration
        ClientConfig config = ClientConfig.builder()
            .baseUrl("https://your-api-domain.com")  // Replace with your API base URL
            .appId("your_app_id")                    // Replace with your app ID
            .appSecret("your_app_secret")            // Replace with your app secret
            .connectTimeout(15000)                   // 15 seconds
            .readTimeout(15000)
            .maxRetries(3)
            .build();
        
        MessagePushClient client = new MessagePushClient(config);
        
        try {
            // Example: Send verification code to multiple users
            BatchSendRequest request = BatchSendRequest.builder()
                .channelId(1)
                .receivers(Arrays.asList(
                    "13800138000",
                    "13800138001",
                    "13800138002"
                ))
                .templateParam("code", "123456")
                .templateParam("time", "5")
                .signatureName("YourCompany")
                .build();
            
            System.out.println("Sending batch messages to " + request.getReceivers().size() + " receivers...");
            
            BatchSendResponse response = client.sendBatch(request);
            
            System.out.println("\nBatch send completed!");
            System.out.println("Batch ID: " + response.getBatchId());
            System.out.println("Total Count: " + response.getTotalCount());
            System.out.println("Success Count: " + response.getSuccessCount());
            System.out.println("Failed Count: " + response.getFailedCount());
            System.out.println("Success Rate: " + 
                (response.getSuccessCount() * 100.0 / response.getTotalCount()) + "%");
            System.out.println("Created At: " + response.getCreatedAt());
            
        } catch (Exception e) {
            System.err.println("Batch send failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            client.close();
        }
    }
}

