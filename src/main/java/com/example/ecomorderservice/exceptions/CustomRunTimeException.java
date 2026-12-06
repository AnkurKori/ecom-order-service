package com.example.ecomorderservice.exceptions;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;

public class CustomRunTimeException extends RuntimeException{

    private final HttpStatusCode statusCode;
    private final HttpHeaders headers;

    public CustomRunTimeException(HttpStatusCode statusCode,HttpHeaders headers) {
        super("Http Error"+statusCode);
        this.statusCode=statusCode;
        this.headers=headers;
    }
}
