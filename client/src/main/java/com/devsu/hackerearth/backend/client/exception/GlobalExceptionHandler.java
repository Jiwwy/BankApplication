package com.devsu.hackerearth.backend.client.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessage> customErrorException(ResourceNotFoundException exception, WebRequest request) {
        return new ResponseEntity<>(buildErrorMessage(exception, request, HttpStatus.NOT_FOUND), HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorMessage> badRequestException(BadRequestException exception, WebRequest request) {
        return new ResponseEntity<>(buildErrorMessage(exception, request, HttpStatus.BAD_REQUEST),
                HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> globalExceptionHandler(Exception exception, WebRequest request) {
        return new ResponseEntity<>(buildErrorMessage(exception, request, HttpStatus.INTERNAL_SERVER_ERROR),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ErrorMessage buildErrorMessage(Exception exception, WebRequest request, HttpStatus status) {
        return ErrorMessage.builder()
                .status(status.value())
                .date(new Date())
                .message(exception.getMessage())
                .description(request.getDescription(false))
                .build();
    }

}

