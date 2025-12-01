package com.cnb.push.response;

import com.google.gson.annotations.SerializedName;

/**
 * Generic API response wrapper
 */
public class ApiResponse<T> {
    
    @SerializedName("code")
    private Integer code;
    
    @SerializedName("message")
    private String message;
    
    @SerializedName("data")
    private T data;
    
    public ApiResponse() {
    }
    
    public ApiResponse(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public void setCode(Integer code) {
        this.code = code;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    /**
     * Check if the API call was successful
     */
    public boolean isSuccess() {
        return code != null && code == 0;
    }
    
    @Override
    public String toString() {
        return "ApiResponse{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}

