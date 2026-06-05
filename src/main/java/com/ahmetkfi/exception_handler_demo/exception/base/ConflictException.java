package com.ahmetkfi.exception_handler_demo.exception.base;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;

public abstract class ConflictException  extends BaseException {
    protected ConflictException(ErrorCode errorCode) {
        super(errorCode);
    }
    protected ConflictException(ErrorCode errorCode, String customMessage) {
        super(errorCode, customMessage);
    }
}

