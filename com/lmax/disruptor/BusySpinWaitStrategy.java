package com.lmax.disruptor;

public final class BusySpinWaitStrategy implements WaitStrategy {
    @Override  // com.lmax.disruptor.WaitStrategy
    public void signalAllWhenBlocking() {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public long waitFor(long v, Sequence sequence0, Sequence sequence1, SequenceBarrier sequenceBarrier0) throws AlertException, InterruptedException {
    }
}

