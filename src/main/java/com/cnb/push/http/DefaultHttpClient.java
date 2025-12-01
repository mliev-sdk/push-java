package com.cnb.push.http;

import com.cnb.push.config.ClientConfig;
import com.cnb.push.exception.ApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * Default HTTP client implementation using HttpURLConnection
 */
public class DefaultHttpClient implements HttpClient {
    
    private static final Logger logger = LoggerFactory.getLogger(DefaultHttpClient.class);
    
    private final ClientConfig config;
    
    public DefaultHttpClient(ClientConfig config) {
        this.config = config;
    }
    
    @Override
    public String get(String url, Map<String, String> headers) {
        return execute("GET", url, headers, null);
    }
    
    @Override
    public String post(String url, Map<String, String> headers, String body) {
        return execute("POST", url, headers, body);
    }
    
    @Override
    public void close() {
        // HttpURLConnection doesn't need explicit cleanup
    }
    
    private String execute(String method, String urlString, Map<String, String> headers, String body) {
        HttpURLConnection connection = null;
        int retries = 0;
        Exception lastException = null;
        
        while (retries <= config.getMaxRetries()) {
            try {
                URL url = new URL(urlString);
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod(method);
                connection.setConnectTimeout(config.getConnectTimeout());
                connection.setReadTimeout(config.getReadTimeout());
                connection.setDoInput(true);
                
                // Set headers
                if (headers != null) {
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        connection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                
                // Send request body
                if (body != null && !body.isEmpty()) {
                    connection.setDoOutput(true);
                    try (OutputStream os = connection.getOutputStream()) {
                        byte[] input = body.getBytes(StandardCharsets.UTF_8);
                        os.write(input, 0, input.length);
                        os.flush();
                    }
                }
                
                // Get response code
                int responseCode = connection.getResponseCode();
                
                // Read response
                String responseBody;
                if (responseCode >= 200 && responseCode < 300) {
                    responseBody = readResponse(connection.getInputStream());
                } else {
                    responseBody = readResponse(connection.getErrorStream());
                }
                
                if (responseCode >= 200 && responseCode < 300) {
                    logger.debug("HTTP {} {} returned {}: {}", method, urlString, responseCode, responseBody);
                    return responseBody;
                } else {
                    logger.warn("HTTP {} {} returned {}: {}", method, urlString, responseCode, responseBody);
                    throw new ApiException(responseCode, null, "HTTP request failed with status " + responseCode + ": " + responseBody);
                }
                
            } catch (IOException e) {
                lastException = e;
                retries++;
                
                if (retries <= config.getMaxRetries()) {
                    logger.warn("HTTP request failed, retrying ({}/{}): {}", retries, config.getMaxRetries(), e.getMessage());
                    try {
                        Thread.sleep(config.getRetryDelay());
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new ApiException("HTTP request interrupted", ie);
                    }
                }
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }
        
        // All retries exhausted
        throw new ApiException("HTTP request failed after " + config.getMaxRetries() + " retries", lastException);
    }
    
    private String readResponse(java.io.InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return "";
        }
        
        StringBuilder response = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
        }
        return response.toString();
    }
}

