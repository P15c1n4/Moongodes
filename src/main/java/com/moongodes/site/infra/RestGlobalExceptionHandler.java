package com.moongodes.site.infra;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class RestGlobalExceptionHandler {

/*   @ExceptionHandler(JsonProcessingException.class)
    private ResponseEntity<RestErrorMenssage> JsonProcessGenericError(JsonProcessingException e){
        RestErrorMenssage badRequest = new RestErrorMenssage(HttpStatus.BAD_REQUEST, "Json format is not valid.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(badRequest);
    }*/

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

    @ExceptionHandler(InvalidUploadKeyException.class)
    public ResponseEntity<String> handleInvalidKeyException(InvalidUploadKeyException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
