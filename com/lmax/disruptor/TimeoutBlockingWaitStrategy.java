package com.lmax.disruptor;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class TimeoutBlockingWaitStrategy implements WaitStrategy {
    private final Lock lock;
    private final Condition processorNotifyCondition;
    private final long timeoutInNanos;

    public TimeoutBlockingWaitStrategy(long v, TimeUnit timeUnit0) {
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

