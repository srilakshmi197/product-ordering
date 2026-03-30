package com.example.productordermanagement.dto.common;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ApiResponse<T> {
    private Instant timestamp;
    private int status;
    private String message;
    private T data;
}
