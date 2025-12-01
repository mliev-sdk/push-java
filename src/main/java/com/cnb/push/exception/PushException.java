package com.cnb.push.exception;

/**
 * Base exception for Message Push SDK
 */
public class PushException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    private Integer errorCode;
    
    public PushException(String message) {
        super(message);
    }
    
    public PushException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public PushException(Integer errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public PushException(Integer errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    public Integer getErrorCode() {
        return errorCode;
    }
    
    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }
}

