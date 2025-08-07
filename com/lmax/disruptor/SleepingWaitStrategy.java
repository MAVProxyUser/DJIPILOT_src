package com.lmax.disruptor;

public final class SleepingWaitStrategy implements WaitStrategy {
    private static final int DEFAULT_RETRIES;
    private static final long DEFAULT_SLEEP;
    private final int retries;
    private final long sleepTimeNs;

    public SleepingWaitStrategy() {
    }

    public SleepingWaitStrategy(int v) {
        this(v, 100L);
    }

    public SleepingWaitStrategy(int v, long v1) {
    }

    private int applyWaitMethod(SequenceBarrier sequenceBarrier0, int v) throws AlertException {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public void signalAllWhenBlocking() {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public long waitFor(long v, Sequence sequence0, Sequence sequence1, SequenceBarrier sequenceBarrier0) throws AlertException {
    }
}

