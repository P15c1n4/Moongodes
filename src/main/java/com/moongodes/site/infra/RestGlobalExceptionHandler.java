package com.moongodes.site.infra;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@ControllerAdvice
public class RestGlobalExceptionHandler {

    @ExceptionHandler(CustomIllegalArgumentException.class)
    private ResponseEntity<RestErrorMenssage> CustomIllegalArgumentError(CustomIllegalArgumentException e) {
        RestErrorMenssage errorResponse = new RestErrorMenssage(e.getStatus(), e.getMessage());
        return ResponseEntity.status(e.getStatus()).body(errorResponse);
    }

    @ExceptionHandler(CustomJsonProcessingException.class)
    private ResponseEntity<RestErrorMenssage> handleCustomJsonError(CustomJsonProcessingException e) {
        RestErrorMenssage errorResponse = new RestErrorMenssage(e.getStatus(), e.getMessage());
        return ResponseEntity.status(e.getStatus()).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RestErrorMenssage> handleValidationExceptions(MethodArgumentNotValidException ex) {
        RestErrorMenssage badRequest = new RestErrorMenssage(HttpStatus.BAD_REQUEST, "Invalid parameters received.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(badRequest);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<RestErrorMenssage> handleBase64DecodingException(IllegalArgumentException ex) {
        RestErrorMenssage badRequest = new RestErrorMenssage(HttpStatus.BAD_REQUEST, "Invalid parameters received.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(badRequest);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<RestErrorMenssage> apiValidationFail(HandlerMethodValidationException ex) {
        RestErrorMenssage badRequest = new RestErrorMenssage(HttpStatus.BAD_REQUEST, "Invalid parameters received.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(badRequest);
    }

    @ExceptionHandler(InvalidUploadKeyException.class)
    public ResponseEntity<String> handleInvalidKeyException(InvalidUploadKeyException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

}
