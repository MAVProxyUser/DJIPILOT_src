package com.dji.industry.pilot.data.exception;

public class TokenInvalidException extends RuntimeException {
    private int code;
    private String message;

    public TokenInvalidException(int v, String s) {
        this.code = v;
        this.message = s;
    }

    public int getCode() {
    }

    @Override
    public String getMessage() {
    }
}

