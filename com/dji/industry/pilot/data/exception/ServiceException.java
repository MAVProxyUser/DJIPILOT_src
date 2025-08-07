package com.dji.industry.pilot.data.exception;

public class ServiceException extends RuntimeException {
    private int code;
    private String message;

    public ServiceException(int v, String s) {
    }

    public int getCode() {
        return this.code;
    }

    @Override
    public String getMessage() {
    }

    public boolean isServiceError() {
    }
}

