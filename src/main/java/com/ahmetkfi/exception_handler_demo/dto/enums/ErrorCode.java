package com.ahmetkfi.exception_handler_demo.dto.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // 404 - Not found errors
    USER_NOT_FOUND(HttpStatus.NOT_FOUND,"USER_001","User not found"),
    GLOBAL_NOT_FOUND(HttpStatus.NOT_FOUND,"GLOBAL_001","Resource not found"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND,"RESOURCE_001" ,"Resource not found" ),
    // 400 - Bad request
    INVALID_INPUT(HttpStatus.BAD_REQUEST,"GLOBAL_002","Invalid input"),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST,"GLOBAL_003","Validation failed"),
    INVALID_JSON(HttpStatus.BAD_REQUEST,"GLOBAL_004","Malformed JSON request"),
    TYPE_MISMATCH(HttpStatus.BAD_REQUEST,"GLOBAL_005","Type mismatch in request"),

    //409 - Conflict
    USER_ALREADY_EXISTS(HttpStatus.CONFLICT,"USER_002","User already exists"),
    DUPLICATE_ENTRY(HttpStatus.CONFLICT,"GLOBAL_006","Duplicate entry"),

    // 403- Forbidden
    ACCESS_DENIED(HttpStatus.FORBIDDEN,"AUTH_001","Access denied"),

    // 405 - Method Not Allowed
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED,"GLOBAL_007","HTTP Method not allowed"),

    // 500 - Internal Server Error
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR,"GLOBAL_008","An unexpected error occurred");


    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
