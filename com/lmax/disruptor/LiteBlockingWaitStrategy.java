package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class LiteBlockingWaitStrategy implements WaitStrategy {
    private final Lock lock;
    private final Condition processorNotifyCondition;
    private final AtomicBoolean signalNeeded;

    @Override  // com.lmax.disruptor.WaitStrategy
    public void signalAllWhenBlocking() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public long waitFor(long v, Sequence sequence0, Sequence sequence1, SequenceBarrier sequenceBarrier0) throws AlertException, InterruptedException {
    }
}

