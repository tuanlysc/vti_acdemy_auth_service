package com.trydev.authservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {

    DEPARTMENT_NOT_FOUND(400, "Department not found", HttpStatus.NOT_FOUND),
    USER_NOT_FOUND(400, "User Not Found", HttpStatus.NOT_FOUND),
    ROLE_INVALID(400, "Role Is Valid", HttpStatus.BAD_REQUEST),
    ;

    private final int code;
    private final String message;
    private final HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }
}
