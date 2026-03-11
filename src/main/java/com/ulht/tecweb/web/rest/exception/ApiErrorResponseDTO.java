package com.ulht.tecweb.web.rest.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class ApiErrorResponseDTO {
    private int status;
    private String message;
    private String entityName;
    private String errorCode;
    private Instant timestamp;
}
