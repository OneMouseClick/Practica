package com.example.springdatabasicdemo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class BuyerNotFoundAdvice {
    @ResponseBody
    @ExceptionHandler(BuyerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String buyerNotFoundHandler(BuyerNotFoundException ex) {
        return ex.getMessage();
    }
}
class BuyerNotFoundException extends RuntimeException {
    BuyerNotFoundException(Integer id) {
        super("Could not find buyer " + id);
    }
}