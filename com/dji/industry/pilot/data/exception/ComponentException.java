package com.dji.industry.pilot.data.exception;

public class ComponentException extends Exception {
    private int code;
    private String message;

    public ComponentException() {
        super("Component is unavailable.");
    }

    public ComponentException(int v, String s) {
    }

    public ComponentException(Error errorCode$Error0) {
    }

    public ComponentException(String s) {
    }

    public ComponentException(String s, Throwable throwable0) {
    }

    public ComponentException(Throwable throwable0) {
        super(throwable0);
    }

    public int getCode() {
    }
}

