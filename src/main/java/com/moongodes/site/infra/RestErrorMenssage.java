package com.moongodes.site.infra;

import org.springframework.http.HttpStatus;

public class RestErrorMenssage {

    private HttpStatus httpStatus;
    private String menssage;


    public RestErrorMenssage(HttpStatus httpStatus, String menssage){
        this.httpStatus = httpStatus;
        this.menssage = menssage;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getMenssage() {
        return menssage;
    }

    public void setMenssage(String menssage) {
        this.menssage = menssage;
    }
}
