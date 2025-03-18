package com.moongodes.site.infra;

public class InvalidUploadKeyException extends RuntimeException{

    public InvalidUploadKeyException(String message) {
        super(message);
    }
}
