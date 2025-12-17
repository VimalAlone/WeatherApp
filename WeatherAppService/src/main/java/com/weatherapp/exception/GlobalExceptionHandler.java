package com.weatherapp.exception;

import com.weatherapp.model.Error;
import com.weatherapp.model.Errordetails;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebInputException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Error> handleConstraintViolation(ConstraintViolationException ex) {

        List<Errordetails> errors = new ArrayList<>();
        String requestId = UUID.randomUUID().toString();

        ex.getConstraintViolations().forEach(violation -> {
            String path = violation.getPropertyPath().toString();   // e.g. "weatherGet.latitude"
            String message = violation.getMessage();
            String field = path.split("\\.")[1];    // e.g. "must be less than or equal to 90"
            errors.add(new Errordetails()
                    .issue("Invalid Value provided for " + field)
                    .action(field + " " + message)
            );
        });

        return ResponseEntity.badRequest().body(new Error().requestId(requestId).errorDetails(errors));
    }

    @ExceptionHandler(ServerWebInputException.class)
    public ResponseEntity<Error> handleServerWebInput(ServerWebInputException ex) {

        List<Errordetails> errors = new ArrayList<>();
        String requestId = UUID.randomUUID().toString();

        String paramName = ex.getMethodParameter() != null
                ? ex.getMethodParameter().getParameterName()
                : "unknown";

        errors.add(new Errordetails()
                .issue("Missing or invalid parameter: " + paramName)
                .action(paramName + " is required or has invalid value")
        );

        return ResponseEntity.badRequest()
                .body(new Error().requestId(requestId).errorDetails(errors));
    }


}
