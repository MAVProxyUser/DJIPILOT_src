package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicBoolean;

public final class BatchEventProcessor implements EventProcessor {
    private final BatchStartAware batchStartAware;
    private final DataProvider dataProvider;
    private final EventHandler eventHandler;
    private ExceptionHandler exceptionHandler;
    private final AtomicBoolean running;
    private final Sequence sequence;
    private final SequenceBarrier sequenceBarrier;
    private final TimeoutHandler timeoutHandler;

    public BatchEventProcessor(DataProvider dataProvider0, SequenceBarrier sequenceBarrier0, EventHandler eventHandler0) {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public Sequence getSequence() {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public void halt() {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public boolean isRunning() {
    }

    private void notifyShutdown() {
    }

    private void notifyStart() {
        EventHandler eventHandler0 = this.eventHandler;
        if((eventHandler0 instanceof LifecycleAware)) {
            try {
                ((LifecycleAware)eventHandler0).onStart();
            }
            catch(Throwable throwable0) {
                this.exceptionHandler.handleOnStartException(throwable0);
            }
            return;
        }
    }

    private void notifyTimeout(long v) {
    }

    @Override
    public void run() {
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler0) {
        if(exceptionHandler0 != null) {
            this.exceptionHandler = exceptionHandler0;
            return;
        }
        throw new NullPointerException();
    }
}

