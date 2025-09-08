package com.example.springdatabasicdemo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class AgentNotFoundAdvice {
    @ResponseBody
    @ExceptionHandler(AgentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String agentNotFoundHandler(AgentNotFoundException ex) {
        return ex.getMessage();
    }
}

// Обработчик ошибки NotFound
class AgentNotFoundException extends RuntimeException {
    AgentNotFoundException(Integer id) {
        super("Could not find agent " + id);
    }
}
