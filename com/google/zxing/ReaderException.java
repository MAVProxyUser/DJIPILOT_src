package com.google.zxing;

public abstract class ReaderException extends Exception {
    protected static final StackTraceElement[] NO_TRACE;
    protected static final boolean isStackTrace;

    static {
    }

    ReaderException() {
    }

    ReaderException(Throwable throwable0) {
        super(throwable0);
    }

    @Override
    public final Throwable fillInStackTrace() {
    }
}

