package com.angelsiliezar.apisales.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.angelsiliezar.apisales.util.BadFormatException;
import com.angelsiliezar.apisales.util.ResourceNotFoundException;

@ControllerAdvice
public class ExceptionController {

    private final Map<String, Object> response = new HashMap<>();

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> resourceNotFoundException(ResourceNotFoundException e) {

        response.put("message", e.getMessage());
        response.put("status", HttpStatus.NOT_FOUND.value());

        System.err.println("---------------ERROR: " + response.get("message"));

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(BadFormatException.class)
    public ResponseEntity<Map<String, Object>> badFormatException(BadFormatException e) {
        response.put("message", e.getMessage());
        response.put("status", HttpStatus.BAD_REQUEST.value());

        System.err.println("---------------ERROR: " + response.get("message"));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> httpMessageNotReadableException(HttpMessageNotReadableException e) {

        response.put("message",
                "Invalid format. Please check the data types of the fields.");
        response.put("status", HttpStatus.BAD_REQUEST.value());

        System.err.println("---------------ERROR: " + response.get("message") + " : " + e.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> methodArgumentNotValidException(MethodArgumentNotValidException e) {

        response.put("message", e.getBindingResult().getAllErrors().get(0).getDefaultMessage());
        response.put("status", HttpStatus.BAD_REQUEST.value());

        System.err.println("---------------ERROR: " + response.get("message"));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> exception(Exception e) {

        response.put("message", "An unexpected error occurred. Please try again later." + e.getMessage());
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

        System.err.println("---------------ERROR: " + e.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

    }
}
