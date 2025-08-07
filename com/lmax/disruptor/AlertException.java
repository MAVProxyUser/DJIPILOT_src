package com.lmax.disruptor;

public final class AlertException extends Exception {
    public static final AlertException INSTANCE;

    static {
    }

    @Override
    public Throwable fillInStackTrace() {
    }
}

