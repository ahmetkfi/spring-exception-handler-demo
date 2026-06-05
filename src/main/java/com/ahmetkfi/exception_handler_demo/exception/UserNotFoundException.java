package com.ahmetkfi.exception_handler_demo.exception;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;
import com.ahmetkfi.exception_handler_demo.exception.base.NotFoundException;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException(){
        super (ErrorCode.USER_NOT_FOUND);
    }
    public UserNotFoundException(Long id){
        super(ErrorCode.USER_NOT_FOUND,"User with id " + id + " not found");
    }

    public UserNotFoundException(String email){
        super(ErrorCode.USER_NOT_FOUND,"User with email " + email + " not found");
    }
}
