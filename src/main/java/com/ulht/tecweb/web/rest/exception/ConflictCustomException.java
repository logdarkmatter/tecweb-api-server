package com.ulht.tecweb.web.rest.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception for handling conflict exceptions with meaningful messages.
 */
@Getter
@AllArgsConstructor
@ResponseStatus(HttpStatus.CONFLICT)
public class ConflictCustomException extends RuntimeException {

    private final String defaultMessage;
    private final String entityName;
    private final String errorKey;
}
