package com.ulht.tecweb.web.rest.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception for handling not found exceptions with meaningful messages.
 */
@Getter
@AllArgsConstructor
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundCustomException extends RuntimeException {

    private final String defaultMessage;
    private final String entityName;
    private final String errorKey;
}
