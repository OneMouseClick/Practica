// Обработчик ошибки NotFound
package com.example.springdatabasicdemo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class PropertyNotFoundAdvice {
    @ResponseBody
    @ExceptionHandler(PropertyNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String propertyNotFoundHandler(PropertyNotFoundException ex) {
        return ex.getMessage();
    }
}
class PropertyNotFoundException extends RuntimeException {
    PropertyNotFoundException(Integer id) {
        super("Could not find property " + id);
    }
}