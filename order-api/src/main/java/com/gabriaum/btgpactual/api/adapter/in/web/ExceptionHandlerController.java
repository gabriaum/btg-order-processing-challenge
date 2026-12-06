package com.gabriaum.btgpactual.api.adapter.in.web;

import com.gabriaum.btgpactual.api.domain.exception.CustomerNotFoundException;
import com.gabriaum.btgpactual.api.domain.exception.OrderNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerController {
    @ExceptionHandler({CustomerNotFoundException.class, OrderNotFoundException.class})
    public ProblemDetail handleNotFound(RuntimeException ex) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Resource not found");
        return problem;
    }
}