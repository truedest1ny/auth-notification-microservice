package com.kozel.auth.web.controller;

import com.kozel.auth.service.dto.ErrorResponseDto;
import com.kozel.auth.service.exception.DataConflictException;
import com.kozel.auth.service.exception.ImmutableFieldException;
import com.kozel.auth.service.exception.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.messaging.handler.annotation.support.MethodArgumentTypeMismatchException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private static final String INTERNAL_SERVER_ERROR_MESSAGE =
            "An internal server error occurred";
    private static final String FORBIDDEN_MESSAGE =
            "Access Denied : You do not have permission to access this resource";
    private static final String CONFLICT_MESSAGE =
            "The provided data violates a unique constraint";

    @ExceptionHandler({UsernameNotFoundException.class,
                        ResourceNotFoundException.class,
                        NoResourceFoundException.class})
    public ResponseEntity<ErrorResponseDto> handleNotFoundException(
            Exception ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                ex.getMessage(), request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({IllegalArgumentException.class,
                        ImmutableFieldException.class,
                        MethodArgumentTypeMismatchException.class,
                        HttpMessageNotReadableException.class})
    public ResponseEntity<ErrorResponseDto> handleBadRequest(
            Exception ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                ex.getMessage(), request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponseDto> handleHttpRequestMethodNotSupportedException(
            HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                ex.getMessage(), request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponseDto> handleGlobalException(
            Exception ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                INTERNAL_SERVER_ERROR_MESSAGE, request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({AuthorizationDeniedException.class,
                        AccessDeniedException.class})
    public ResponseEntity<ErrorResponseDto> handleAccessDeniedException(
            Exception ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                FORBIDDEN_MESSAGE,
                request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler({DataIntegrityViolationException.class,
                        DataConflictException.class})
    public ResponseEntity<ErrorResponseDto> handleConflictException(
            Exception ex, HttpServletRequest request) {
        log(ex);
        ErrorResponseDto errorDetails = buildErrorResponse(
                CONFLICT_MESSAGE,
                request.getRequestURI());
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
    }

    private ErrorResponseDto buildErrorResponse(String message, String path) {
        ErrorResponseDto errorDetails = new ErrorResponseDto();
        errorDetails.setTimestamp(LocalDateTime.now());
        errorDetails.setMessage(message);
        errorDetails.setPath(path);
        return errorDetails;
    }

    private void log(Throwable e) {
        log.error("Error occurred: ", e);
    }
}
