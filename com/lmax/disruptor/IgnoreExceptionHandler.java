package com.lmax.disruptor;

import java.util.logging.Level;
import java.util.logging.Logger;

public final class IgnoreExceptionHandler implements ExceptionHandler {
    private static final Logger LOGGER;
    private final Logger logger;

    static {
    }

    public IgnoreExceptionHandler() {
    }

    public IgnoreExceptionHandler(Logger logger0) {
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
        this.logger.log(Level.INFO, "Exception during onStart()", throwable0);
    }
}

