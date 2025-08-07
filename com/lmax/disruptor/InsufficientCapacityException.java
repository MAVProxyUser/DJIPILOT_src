package com.lmax.disruptor;

public final class InsufficientCapacityException extends Exception {
    public static final InsufficientCapacityException INSTANCE;

    static {
    }

    @Override
    public Throwable fillInStackTrace() {
    }
}

