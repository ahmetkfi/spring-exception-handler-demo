package com.ahmetkfi.exception_handler_demo.exception.base;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;

public abstract class NotFoundException  extends BaseException {
    protected NotFoundException(ErrorCode errorCode) {
        super(errorCode);
    }
    protected NotFoundException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
