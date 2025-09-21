package com.global_service.util;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
@AllArgsConstructor
@Data
public class ApiResponse<T> {
	private int status;
    private String message;
    private LocalDateTime timestamp;
    private T data;
}
