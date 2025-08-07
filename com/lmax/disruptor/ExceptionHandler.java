package com.lmax.disruptor;

public interface ExceptionHandler {
    void handleEventException(Throwable arg1, long arg2, Object arg3);

    void handleOnShutdownException(Throwable arg1);

    void handleOnStartException(Throwable arg1);
}

