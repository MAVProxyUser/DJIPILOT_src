package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicBoolean;

public final class WorkProcessor implements EventProcessor {
    private final EventReleaser eventReleaser;
    private final ExceptionHandler exceptionHandler;
    private final RingBuffer ringBuffer;
    private final AtomicBoolean running;
    private final Sequence sequence;
    private final SequenceBarrier sequenceBarrier;
    private final TimeoutHandler timeoutHandler;
    private final WorkHandler workHandler;
    private final Sequence workSequence;

    public WorkProcessor(RingBuffer ringBuffer0, SequenceBarrier sequenceBarrier0, WorkHandler workHandler0, ExceptionHandler exceptionHandler0, Sequence sequence0) {
    }

    static Sequence access$000(WorkProcessor workProcessor0) {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public Sequence getSequence() {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public void halt() {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public boolean isRunning() {
        return this.running.get();
    }

    private void notifyShutdown() {
    }

    private void notifyStart() {
    }

    private void notifyTimeout(long v) {
        try {
            if(this.timeoutHandler != null) {
                this.timeoutHandler.onTimeout(v);
                return;
            }
        }
        catch(Throwable throwable0) {
            this.exceptionHandler.handleEventException(throwable0, v, null);
            return;
        }
    }

    @Override
    public void run() {
    }

    class com.lmax.disruptor.WorkProcessor.1 implements EventReleaser {
        com.lmax.disruptor.WorkProcessor.1(WorkProcessor workProcessor0) {
        }

        @Override  // com.lmax.disruptor.EventReleaser
        public void release() {
        }
    }

}

