package com.lmax.disruptor;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class LiteTimeoutBlockingWaitStrategy implements WaitStrategy {
    private final Lock lock;
    private final Condition processorNotifyCondition;
    private final AtomicBoolean signalNeeded;
    private final long timeoutInNanos;

    public LiteTimeoutBlockingWaitStrategy(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public void signalAllWhenBlocking() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public long waitFor(long v, Sequence sequence0, Sequence sequence1, SequenceBarrier sequenceBarrier0) throws AlertException, InterruptedException, TimeoutException {
    }
}

