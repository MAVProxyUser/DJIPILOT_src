package com.alibaba.sdk.android.oss;

public class ClientException extends Exception {
    private Boolean canceled;

    public ClientException() {
    }

    public ClientException(String s) {
    }

    public ClientException(String s, Throwable throwable0) {
    }

    public ClientException(String s, Throwable throwable0, Boolean boolean0) {
    }

    public ClientException(Throwable throwable0) {
    }

    @Override
    public String getMessage() {
    }

    public Boolean isCanceledException() {
    }
}

