package com.angelsiliezar.apisales.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BadFormatException extends RuntimeException {
    public BadFormatException(String message) {
        super(message);
    }

}
