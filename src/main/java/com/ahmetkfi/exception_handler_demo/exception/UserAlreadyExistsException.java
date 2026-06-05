package com.ahmetkfi.exception_handler_demo.exception;

import com.ahmetkfi.exception_handler_demo.dto.enums.ErrorCode;
import com.ahmetkfi.exception_handler_demo.exception.base.ConflictException;

public class UserAlreadyExistsException extends ConflictException {
    public UserAlreadyExistsException(){
        super(ErrorCode.USER_ALREADY_EXISTS);
    }
    public UserAlreadyExistsException(Long id){
        super(ErrorCode.USER_ALREADY_EXISTS,"User with id " + id + " already exists");
    }
    public UserAlreadyExistsException(String email){
        super(ErrorCode.USER_ALREADY_EXISTS,"User with email " + email + " already exists");
    }
}
