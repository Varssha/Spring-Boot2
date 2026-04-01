package com.demo.dto;


public class ErrorResponse {

    private String errorCode;
    private Object errorMessage;

    public ErrorResponse(String errorCode, Object errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public Object getErrorMessage() {
        return errorMessage;
    }
}
