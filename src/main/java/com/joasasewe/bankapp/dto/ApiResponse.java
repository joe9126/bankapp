package com.joasasewe.bankapp.dto;

import java.time.Instant;

public record ApiResponse<T>(
    boolean success, 
    int status, 
    String message,
    T data, 
    Instant timestamp
){
    public static <T> ApiResponse<T> success(int status, String message, T data){
        return new ApiResponse<T>(true, status, message, data, Instant.now());
    }

    public static <T> ApiResponse<T> error(int status, String message){
        return new ApiResponse<T>(false, status, message, null, Instant.now());
    }
} 
