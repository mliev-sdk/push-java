package com.cnb.push.http;

import java.util.Map;

/**
 * HTTP client interface
 */
public interface HttpClient {
    
    /**
     * Execute GET request
     * 
     * @param url Request URL
     * @param headers Request headers
     * @return Response body as string
     */
    String get(String url, Map<String, String> headers);
    
    /**
     * Execute POST request
     * 
     * @param url Request URL
     * @param headers Request headers
     * @param body Request body
     * @return Response body as string
     */
    String post(String url, Map<String, String> headers, String body);
    
    /**
     * Close client and release resources
     */
    void close();
}

