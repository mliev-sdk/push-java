package com.cnb.push.auth;

import com.cnb.push.exception.AuthException;
import com.cnb.push.util.JsonUtil;
import com.cnb.push.util.StringUtil;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * HMAC-SHA256 signature generator
 */
public class SignatureGenerator {
    
    private static final String HMAC_SHA256 = "HmacSHA256";
    
    private final String appSecret;
    
    public SignatureGenerator(String appSecret) {
        if (StringUtil.isEmpty(appSecret)) {
            throw new IllegalArgumentException("appSecret cannot be empty");
        }
        this.appSecret = appSecret;
    }
    
    /**
     * Generate signature for API request
     * 
     * Signature algorithm:
     * SignContent = Method + Path + SortedParams + Timestamp + Nonce
     * Signature = Hex(HMAC-SHA256(SignContent, AppSecret))
     * 
     * @param method HTTP method (e.g., "POST", "GET")
     * @param path API path (e.g., "/api/v1/messages")
     * @param params Request parameters (will be sorted by key)
     * @param timestamp Unix timestamp in seconds
     * @param nonce Random string for replay protection
     * @return Hex-encoded signature
     */
    public String generate(String method, String path, Map<String, Object> params, 
                          String timestamp, String nonce) {
        if (StringUtil.isEmpty(method)) {
            throw new IllegalArgumentException("method cannot be empty");
        }
        if (StringUtil.isEmpty(path)) {
            throw new IllegalArgumentException("path cannot be empty");
        }
        if (StringUtil.isEmpty(timestamp)) {
            throw new IllegalArgumentException("timestamp cannot be empty");
        }
        if (StringUtil.isEmpty(nonce)) {
            throw new IllegalArgumentException("nonce cannot be empty");
        }
        
        // Sort parameters by key
        String sortedParams = "";
        if (params != null && !params.isEmpty()) {
            sortedParams = JsonUtil.sortedMapToJson(params);
        }
        
        // Build signature content: method + path + sorted_params + timestamp + nonce
        String signContent = method + path + sortedParams + timestamp + nonce;
        
        // Calculate HMAC-SHA256
        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec secretKeySpec = new SecretKeySpec(
                    appSecret.getBytes(StandardCharsets.UTF_8), 
                    HMAC_SHA256
            );
            mac.init(secretKeySpec);
            byte[] hmacBytes = mac.doFinal(signContent.getBytes(StandardCharsets.UTF_8));
            
            // Convert to hex string (lowercase)
            return StringUtil.bytesToHex(hmacBytes);
            
        } catch (NoSuchAlgorithmException e) {
            throw new AuthException("HMAC-SHA256 algorithm not available", e);
        } catch (InvalidKeyException e) {
            throw new AuthException("Invalid secret key", e);
        }
    }
    
    /**
     * Generate signature for GET request (no body parameters)
     */
    public String generate(String method, String path, String timestamp, String nonce) {
        return generate(method, path, null, timestamp, nonce);
    }
    
    /**
     * Generate signature from JSON string (preserves original types)
     * 
     * @param method HTTP method (e.g., "POST", "GET")
     * @param path API path (e.g., "/api/v1/messages")
     * @param json JSON string (will be sorted by key)
     * @param timestamp Unix timestamp in seconds
     * @param nonce Random string for replay protection
     * @return Hex-encoded signature
     */
    public String generateFromJson(String method, String path, String json, 
                                   String timestamp, String nonce) {
        if (StringUtil.isEmpty(method)) {
            throw new IllegalArgumentException("method cannot be empty");
        }
        if (StringUtil.isEmpty(path)) {
            throw new IllegalArgumentException("path cannot be empty");
        }
        if (StringUtil.isEmpty(timestamp)) {
            throw new IllegalArgumentException("timestamp cannot be empty");
        }
        if (StringUtil.isEmpty(nonce)) {
            throw new IllegalArgumentException("nonce cannot be empty");
        }
        
        // Sort JSON by keys
        String sortedJson = StringUtil.isEmpty(json) ? "" : JsonUtil.sortJsonString(json);
        
        // Build signature content: method + path + sorted_json + timestamp + nonce
        String signContent = method + path + sortedJson + timestamp + nonce;
        
        // Calculate HMAC-SHA256
        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec secretKeySpec = new SecretKeySpec(
                    appSecret.getBytes(StandardCharsets.UTF_8), 
                    HMAC_SHA256
            );
            mac.init(secretKeySpec);
            byte[] hmacBytes = mac.doFinal(signContent.getBytes(StandardCharsets.UTF_8));
            
            // Convert to hex string (lowercase)
            return StringUtil.bytesToHex(hmacBytes);
            
        } catch (NoSuchAlgorithmException e) {
            throw new AuthException("HMAC-SHA256 algorithm not available", e);
        } catch (InvalidKeyException e) {
            throw new AuthException("Invalid secret key", e);
        }
    }
}

