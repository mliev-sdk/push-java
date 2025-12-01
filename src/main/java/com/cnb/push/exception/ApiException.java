package com.cnb.push.exception;

/**
 * Exception thrown when API call fails
 */
public class ApiException extends PushException {
    
    private static final long serialVersionUID = 1L;
    
    private int httpStatusCode;
    
    public ApiException(String message) {
        super(message);
    }
    
    public ApiException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public ApiException(Integer errorCode, String message) {
        super(errorCode, message);
    }
    
    public ApiException(Integer errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
    
    public ApiException(int httpStatusCode, Integer errorCode, String message) {
        super(errorCode, message);
        this.httpStatusCode = httpStatusCode;
    }
    
    public int getHttpStatusCode() {
        return httpStatusCode;
    }
    
    public void setHttpStatusCode(int httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
    }
}

