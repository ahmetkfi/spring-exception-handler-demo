package com.ahmetkfi.exception_handler_demo.exception.base;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;

public abstract class BadRequestException extends BaseException {
    protected BadRequestException(ErrorCode errorCode) {
        super(errorCode);
    }
    protected BadRequestException(ErrorCode errorCode, String customMessage) {
        super(errorCode, customMessage);
    }
}
