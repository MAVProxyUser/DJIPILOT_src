package com.lmax.disruptor;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public final class WorkerPool {
    private final RingBuffer ringBuffer;
    private final AtomicBoolean started;
    private final WorkProcessor[] workProcessors;
    private final Sequence workSequence;

    public WorkerPool(EventFactory eventFactory0, ExceptionHandler exceptionHandler0, WorkHandler[] arr_workHandler) {
    }

    public WorkerPool(RingBuffer ringBuffer0, SequenceBarrier sequenceBarrier0, ExceptionHandler exceptionHandler0, WorkHandler[] arr_workHandler) {
    }

    public void drainAndHalt() {
    }

    public Sequence[] getWorkerSequences() {
    }

    public void halt() {
    }

    public boolean isRunning() {
    }

    public RingBuffer start(Executor executor0) {
    }
}

