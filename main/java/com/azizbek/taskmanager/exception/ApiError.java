package com.azizbek.taskmanager.exception;

import lombok.Builder;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.Map;

@Value
@Builder
public class ApiError {
    OffsetDateTime timestamp;
    int status;
    String error;
    String message;
    String path;
    Map<String, Object> details;
}
