package com.ulht.tecweb.web.rest.exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * Global exception handler for the entire application.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles BadRequestAlertException.
     */
    @ExceptionHandler(BadRequestCustomException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleBadRequest(BadRequestCustomException ex) {
        logger.warn("Bad request: {}", ex.getMessage());
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getDefaultMessage(), ex.getEntityName(), ex.getErrorKey(), Instant.now());
        return ResponseEntity.badRequest().body(response);
    }

    /**
     * Handles NotFoundCustomException.
     */
    @ExceptionHandler(NotFoundCustomException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleNotFound(NotFoundCustomException ex) {
        logger.warn("Not found: {}", ex.getMessage());
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.NOT_FOUND.value(), ex.getDefaultMessage(), ex.getEntityName(), ex.getErrorKey(), Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    /**
     * Handles ConflictCustomException.
     */
    @ExceptionHandler(ConflictCustomException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleConflict(ConflictCustomException ex) {
        logger.info("Conflict: {}", ex.getMessage());
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.CONFLICT.value(), ex.getDefaultMessage(), ex.getEntityName(), ex.getErrorKey(), Instant.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    /**
     * Handles BadCredentialsException (401 Forbidden).
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleAccessDenied(BadCredentialsException ex) {
        logger.error("Invalid username or password: {}", ex.getMessage());
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.UNAUTHORIZED.value(), "Invalid username or password:", "", "badcredentials", Instant.now());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    /**
     * Handles JWT exceptions (401 Unauthorized).
     */
    @ExceptionHandler({ExpiredJwtException.class, SignatureException.class, MalformedJwtException.class, JwtException.class})
    public ResponseEntity<ApiErrorResponseDTO> handleJwtExceptions(Exception ex, HttpServletRequest request) {
        logger.error("JWT Exception: {}", ex.getMessage());

        String message;
        HttpStatus status;

        switch (ex) {
            case ExpiredJwtException expiredJwtException -> {
                message = "JWT Token has expired";
                status = HttpStatus.UNAUTHORIZED;
            }
            case SignatureException signatureException -> {
                message = "Invalid JWT signature";
                status = HttpStatus.UNAUTHORIZED;
            }
            case MalformedJwtException malformedJwtException -> {
                message = "Malformed JWT token";
                status = HttpStatus.BAD_REQUEST;
            }
            default -> {
                message = "Invalid JWT token";
                status = HttpStatus.UNAUTHORIZED;
            }
        }
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(status.value(), message, "JWT", request.getRequestURI(), Instant.now());
        return ResponseEntity.status(status).body(response);
    }

    /**
     * Handles AccessDeniedException (403 Forbidden).
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleAccessDenied(AccessDeniedException ex) {
        logger.error("Access denied: {}", ex.getMessage());
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.FORBIDDEN.value(), "You do not have permission to access this resource", "", "accessdenied", Instant.now());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    /**
     * Handles all other unexpected exceptions.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponseDTO> handleGeneralException(Exception ex) {
        logger.error("Unexpected error occurred", ex);
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred", "", "internalservererror", Instant.now());
        return ResponseEntity.internalServerError().body(response);
    }

    /**
     * Handles validation errors for @Valid annotated requests.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponseDTO> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .toList();
        String entityName = Objects.requireNonNull(ex.getBindingResult().getTarget()).getClass().getSimpleName();
        ApiErrorResponseDTO response = new ApiErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), "Validation failed", entityName, String.join(", ", errors), Instant.now());
        return ResponseEntity.badRequest().body(response);
    }
}
