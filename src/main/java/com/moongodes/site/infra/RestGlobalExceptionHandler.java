package com.moongodes.site.infra;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class RestGlobalExceptionHandler {

    @ExceptionHandler(HttpClientErrorException.BadRequest.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    private ResponseEntity<RestErrorMenssage> badRequestGenericError(NoHandlerFoundException e){
        RestErrorMenssage badRequest = new RestErrorMenssage(HttpStatus.BAD_REQUEST, "Requisição inválida");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(badRequest);
    }


}
