package com.lmax.disruptor.dsl;

import com.lmax.disruptor.ExceptionHandler;

public class ExceptionHandlerWrapper implements ExceptionHandler {
    private ExceptionHandler delegate;

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleEventException(Throwable throwable0, long v, Object object0) {
    }

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleOnShutdownException(Throwable throwable0) {
    }

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleOnStartException(Throwable throwable0) {
    }

    public void switchTo(ExceptionHandler exceptionHandler0) {
    }
}

