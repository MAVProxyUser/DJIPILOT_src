package com.lmax.disruptor;

public final class TimeoutException extends Exception {
    public static final TimeoutException INSTANCE;

    static {
    }

    @Override
    public Throwable fillInStackTrace() {
    }
}

