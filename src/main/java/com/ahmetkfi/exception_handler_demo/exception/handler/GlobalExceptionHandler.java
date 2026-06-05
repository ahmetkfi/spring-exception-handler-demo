package com.ahmetkfi.exception_handler_demo.exception.handler;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;
import com.ahmetkfi.exception_handler_demo.dto.response.ErrorResponse;
import com.ahmetkfi.exception_handler_demo.exception.base.BaseException;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(BaseException ex) {
        // Custom base exceptions
        log.error("Base exception caught: code = {}, message= {}", ex.getErrorCode(), ex.getMessage());
        ErrorResponse response = ex.getCustomMessage() != null
                ? ErrorResponse.of(ex.getErrorCode(),ex.getCustomMessage())
                : ErrorResponse.of(ex.getErrorCode());
        return ResponseEntity
                .status(ex.getErrorCode().getHttpStatus())
                .body(response);
    }

    // Validation exceptions
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        log.error("Validation failed : {}",ex.getMessage());
        List<ErrorResponse.ValidationError> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::mapFieldError)
                .toList();
        ErrorResponse response = ErrorResponse.of(ErrorCode.VALIDATION_FAILED,errors);
        return ResponseEntity
                .status(ErrorCode.VALIDATION_FAILED.getHttpStatus())
                .body(response);
    }

    // JPA exceptions
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFoundException(EntityNotFoundException ex) {
        log.error("EntityNotFoundException caught: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.of(ErrorCode.RESOURCE_NOT_FOUND, ex.getMessage());

        return ResponseEntity
                .status(ErrorCode.RESOURCE_NOT_FOUND.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        log.error("DataIntegrityViolationException caught: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.of(ErrorCode.DUPLICATE_ENTRY);

        return ResponseEntity
                .status(ErrorCode.DUPLICATE_ENTRY.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        log.error("HttpMessageNotReadableException caught: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.of(ErrorCode.INVALID_JSON);

        return ResponseEntity
                .status(ErrorCode.INVALID_JSON.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        log.error("MethodArgumentTypeMismatchException caught: param={}, value={}",
                ex.getName(), ex.getValue());

        String customMessage = String.format(
                "Parameter '%s' with value '%s' could not be converted to type '%s'",
                ex.getName(),
                ex.getValue(),
                ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown"
        );

        ErrorResponse response = ErrorResponse.of(ErrorCode.TYPE_MISMATCH, customMessage);

        return ResponseEntity
                .status(ErrorCode.TYPE_MISMATCH.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoHandlerFound(NoHandlerFoundException ex) {
        log.error("NoHandlerFoundException caught: method={}, url={}",
                ex.getHttpMethod(), ex.getRequestURL());

        String customMessage = String.format(
                "No endpoint found for %s %s",
                ex.getHttpMethod(),
                ex.getRequestURL()
        );

        ErrorResponse response = ErrorResponse.of(ErrorCode.RESOURCE_NOT_FOUND, customMessage);

        return ResponseEntity
                .status(ErrorCode.RESOURCE_NOT_FOUND.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        log.error("HttpRequestMethodNotSupportedException caught: method={}", ex.getMethod());

        String customMessage = String.format(
                "HTTP method '%s' is not supported for this endpoint",
                ex.getMethod()
        );

        ErrorResponse response = ErrorResponse.of(ErrorCode.METHOD_NOT_ALLOWED, customMessage);

        return ResponseEntity
                .status(ErrorCode.METHOD_NOT_ALLOWED.getHttpStatus())
                .body(response);
    }

    // -------------------------------------------------------
    // 4. Catch-all — beklenmedik her şey buraya düşer
    // -------------------------------------------------------

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        log.error("Unexpected exception caught: {}", ex.getMessage(), ex);

        ErrorResponse response = ErrorResponse.of(ErrorCode.INTERNAL_SERVER_ERROR);

        return ResponseEntity
                .status(ErrorCode.INTERNAL_SERVER_ERROR.getHttpStatus())
                .body(response);
    }


    private ErrorResponse.ValidationError mapFieldError(FieldError fieldError) {
        return ErrorResponse.ValidationError.of(
                fieldError.getField(),
                fieldError.getRejectedValue(),
                fieldError.getDefaultMessage()
        );
    }
}
