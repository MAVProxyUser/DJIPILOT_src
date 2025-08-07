package com.lmax.disruptor;

import java.util.logging.Logger;

public final class FatalExceptionHandler implements ExceptionHandler {
    private static final Logger LOGGER;
    private final Logger logger;

    static {
        FatalExceptionHandler.LOGGER = Logger.getLogger(FatalExceptionHandler.class.getName());
    }

    public FatalExceptionHandler() {
        this.logger = FatalExceptionHandler.LOGGER;
    }

    public FatalExceptionHandler(Logger logger0) {
        this.logger = logger0;
    }

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleEventException(Throwable throwable0, long v, Object object0) {
    }

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleOnShutdownException(Throwable throwable0) {
    }

    @Override  // com.lmax.disruptor.ExceptionHandler
    public void handleOnStartException(Throwable throwable0) {
    }
}

