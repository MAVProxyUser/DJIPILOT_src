package com.google.protobuf;

public class ServiceException extends Exception {
    private static final long serialVersionUID;

    public ServiceException(String s) {
    }

    public ServiceException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public ServiceException(Throwable throwable0) {
    }
}

