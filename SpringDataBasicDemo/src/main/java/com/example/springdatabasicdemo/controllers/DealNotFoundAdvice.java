package com.example.springdatabasicdemo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class DealNotFoundAdvice {
    @ResponseBody
    @ExceptionHandler(DealNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String dealNotFoundHandler(DealNotFoundException ex) {
        return ex.getMessage();
    }
}

class DealNotFoundException extends RuntimeException {
    DealNotFoundException(Integer id) {
        super("Could not find deal " + id);
    }
}
