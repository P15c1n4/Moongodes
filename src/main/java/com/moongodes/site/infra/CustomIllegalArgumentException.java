package com.moongodes.site.infra;

import org.springframework.http.HttpStatus;

public class CustomIllegalArgumentException extends RuntimeException{
    private final HttpStatus status;

    public CustomIllegalArgumentException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
