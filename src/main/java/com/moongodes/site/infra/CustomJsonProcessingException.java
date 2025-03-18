package com.moongodes.site.infra;

import org.springframework.http.HttpStatus;

public class CustomJsonProcessingException extends RuntimeException {
    private final HttpStatus status;

    public CustomJsonProcessingException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}