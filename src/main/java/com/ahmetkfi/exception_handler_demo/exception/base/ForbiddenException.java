package com.ahmetkfi.exception_handler_demo.exception.base;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;

public abstract class ForbiddenException  extends BaseException {
    public ForbiddenException(ErrorCode errorCode) {
        super(errorCode);
    }
    public ForbiddenException(ErrorCode errorCode, String customMessage){
        super(errorCode, customMessage);
    }
}
