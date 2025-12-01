package com.cnb.push.exception;

/**
 * Exception thrown when authentication fails
 */
public class AuthException extends PushException {
    
    private static final long serialVersionUID = 1L;
    
    public AuthException(String message) {
        super(message);
    }
    
    public AuthException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public AuthException(Integer errorCode, String message) {
        super(errorCode, message);
    }
    
    public AuthException(Integer errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}

