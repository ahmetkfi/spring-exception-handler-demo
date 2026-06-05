package com.ahmetkfi.exception_handler_demo.exception;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;
import com.ahmetkfi.exception_handler_demo.exception.base.BadRequestException;

public class InvalidInputException extends BadRequestException {
    public InvalidInputException() {
        super(ErrorCode.INVALID_INPUT);
    }
    public InvalidInputException(String customMessage) {
        super(ErrorCode.INVALID_INPUT,customMessage);
    }
}
