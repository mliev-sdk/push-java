package com.cnb.push;

import com.cnb.push.auth.SignatureGenerator;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class SignatureGeneratorTest {
    
    private SignatureGenerator generator;
    
    @Before
    public void setUp() {
        generator = new SignatureGenerator("secret123456");
    }
    
    @Test
    public void testGenerateSignature() {
        String method = "POST";
        String path = "/api/v1/messages";
        String timestamp = "1700000000";
        String nonce = "abc123";
        
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("channel_id", 1);
        params.put("receiver", "13800138000");
        
        Map<String, Object> templateParams = new HashMap<String, Object>();
        templateParams.put("code", "123456");
        params.put("template_params", templateParams);
        
        String signature = generator.generate(method, path, params, timestamp, nonce);
        
        assertNotNull(signature);
        assertEquals(64, signature.length()); // SHA256 produces 64 hex characters
        assertTrue(signature.matches("[0-9a-f]{64}")); // All lowercase hex
    }
    
    @Test
    public void testGenerateSignatureWithoutParams() {
        String method = "GET";
        String path = "/api/v1/messages/task123";
        String timestamp = "1700000000";
        String nonce = "abc123";
        
        String signature = generator.generate(method, path, timestamp, nonce);
        
        assertNotNull(signature);
        assertEquals(64, signature.length());
    }
    
    @Test
    public void testSignatureConsistency() {
        String method = "POST";
        String path = "/api/v1/messages";
        String timestamp = "1700000000";
        String nonce = "abc123";
        
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("channel_id", 1);
        params.put("receiver", "13800138000");
        
        String signature1 = generator.generate(method, path, params, timestamp, nonce);
        String signature2 = generator.generate(method, path, params, timestamp, nonce);
        
        assertEquals("Signatures should be consistent for same inputs", signature1, signature2);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testGenerateSignatureWithNullMethod() {
        generator.generate(null, "/api/v1/messages", "1700000000", "abc123");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testGenerateSignatureWithEmptyPath() {
        generator.generate("POST", "", "1700000000", "abc123");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorWithNullSecret() {
        new SignatureGenerator(null);
    }
}

