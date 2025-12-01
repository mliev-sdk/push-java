package com.cnb.push;

import com.cnb.push.config.ClientConfig;
import com.cnb.push.exception.ApiException;
import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.request.SendMessageRequest;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class MessagePushClientTest {
    
    private ClientConfig config;
    
    @Before
    public void setUp() {
        config = ClientConfig.builder()
                .baseUrl("https://example.com")
                .appId("test_app_id")
                .appSecret("test_secret")
                .connectTimeout(5000)
                .readTimeout(5000)
                .maxRetries(2)
                .build();
    }
    
    @Test
    public void testClientCreation() {
        MessagePushClient client = new MessagePushClient(config);
        assertNotNull(client);
        client.close();
    }
    
    @Test
    public void testClientCreationWithSimpleConstructor() {
        MessagePushClient client = new MessagePushClient(
                "https://example.com",
                "test_app_id",
                "test_secret"
        );
        assertNotNull(client);
        client.close();
    }
    
    @Test
    public void testSendMessageRequestBuilder() {
        SendMessageRequest request = SendMessageRequest.builder()
                .channelId(1)
                .receiver("13800138000")
                .templateParam("code", "123456")
                .templateParam("expire_time", "5")
                .signatureName("TestCompany")
                .build();
        
        assertNotNull(request);
        assertEquals(Integer.valueOf(1), request.getChannelId());
        assertEquals("13800138000", request.getReceiver());
        assertEquals("TestCompany", request.getSignatureName());
        assertNotNull(request.getTemplateParams());
        assertEquals(2, request.getTemplateParams().size());
        assertEquals("123456", request.getTemplateParams().get("code"));
    }
    
    @Test
    public void testBatchSendRequestBuilder() {
        BatchSendRequest request = BatchSendRequest.builder()
                .channelId(1)
                .addReceiver("13800138000")
                .addReceiver("13800138001")
                .addReceiver("13800138002")
                .templateParam("content", "System maintenance notice")
                .signatureName("TestCompany")
                .build();
        
        assertNotNull(request);
        assertEquals(Integer.valueOf(1), request.getChannelId());
        assertNotNull(request.getReceivers());
        assertEquals(3, request.getReceivers().size());
        assertEquals("TestCompany", request.getSignatureName());
    }
    
    @Test
    public void testBatchSendRequestWithList() {
        BatchSendRequest request = BatchSendRequest.builder()
                .channelId(1)
                .receivers(Arrays.asList("13800138000", "13800138001"))
                .templateParam("content", "Test message")
                .build();
        
        assertNotNull(request);
        assertEquals(2, request.getReceivers().size());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testClientConfigWithNullBaseUrl() {
        new ClientConfig(null, "app_id", "secret");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testClientConfigWithEmptyAppId() {
        new ClientConfig("https://example.com", "", "secret");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testClientConfigWithNullAppSecret() {
        new ClientConfig("https://example.com", "app_id", null);
    }
    
    @Test
    public void testConfigBuilder() {
        ClientConfig config = ClientConfig.builder()
                .baseUrl("https://example.com")
                .appId("test_app")
                .appSecret("test_secret")
                .connectTimeout(10000)
                .readTimeout(10000)
                .maxRetries(5)
                .retryDelay(2000)
                .corePoolSize(10)
                .maximumPoolSize(20)
                .build();
        
        assertNotNull(config);
        assertEquals("https://example.com", config.getBaseUrl());
        assertEquals("test_app", config.getAppId());
        assertEquals("test_secret", config.getAppSecret());
        assertEquals(10000, config.getConnectTimeout());
        assertEquals(10000, config.getReadTimeout());
        assertEquals(5, config.getMaxRetries());
        assertEquals(2000, config.getRetryDelay());
        assertEquals(10, config.getCorePoolSize());
        assertEquals(20, config.getMaximumPoolSize());
    }
}

