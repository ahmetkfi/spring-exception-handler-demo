package com.ahmetkfi.exception_handler_demo.dto.response;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    private final int status;
    private final String code;
    private final String message;
    private final LocalDateTime timestamp;

    private final List<ValidationError> errors;

    // ErrorCode'dan direkt olarak oluşturmak için
    public static ErrorResponse of(ErrorCode errorCode) {
        return ErrorResponse.builder()
                .status(errorCode.getHttpStatus().value())
                .code(errorCode.getCode())
                .message(errorCode.getCode())
                .timestamp(LocalDateTime.now())
                .build();
    }

    //Custom mesajla oluşturmak için
    public static ErrorResponse of(ErrorCode errorCode, String customMessage) {
        return  ErrorResponse.builder()
                .status(errorCode.getHttpStatus().value())
                .code(errorCode.getCode())
                .message(customMessage)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Validation hataları ile birlikte oluşturmak için
    public static ErrorResponse of(ErrorCode errorCode, List<ValidationError> errors) {
        return ErrorResponse.builder()
                .status(errorCode.getHttpStatus().value())
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .timestamp(LocalDateTime.now())
                .errors(errors)
                .build();
    }

    @Getter
    @Builder
    public static class ValidationError{
        private final String field;
        private final Object rejectedValue;
        private final String message;

        public static  ValidationError of (String field, Object rejectedValue, String message) {
            return ValidationError.builder()
                    .field(field)
                    .rejectedValue(rejectedValue)
                    .message(message)
                    .build();
        }
    }
}
