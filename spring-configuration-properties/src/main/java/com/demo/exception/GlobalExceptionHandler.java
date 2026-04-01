package com.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ErrorResponse handleCustomException(CustomException ex) {
        return new ErrorResponse(
                ex.getErrorCode(),
                ex.getErrorMessage()
        );
    }
    
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleValidationException(MethodArgumentNotValidException ex) {

    	 Map<String, String> errors = new HashMap<>();

    	    ex.getBindingResult().getFieldErrors().forEach(error -> {
    	        errors.put(error.getField(), error.getDefaultMessage());
    	    });

    	    return new ErrorResponse("VALIDATION_ERROR", errors);
    	}

    
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleGenericException(Exception ex) {

        return new ErrorResponse(
                "INTERNAL_SERVER_ERROR",
                ex.getMessage()
        );
    }
}