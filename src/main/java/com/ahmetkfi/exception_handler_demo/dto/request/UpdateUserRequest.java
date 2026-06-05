package com.ahmetkfi.exception_handler_demo.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UpdateUserRequest {

    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @Size(min = 2, max = 20, message = "Role must be between 2 and 20 characters")
    private String role;
}