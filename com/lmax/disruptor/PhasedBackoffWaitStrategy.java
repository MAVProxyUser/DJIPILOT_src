package com.lmax.disruptor;

import java.util.concurrent.TimeUnit;

public final class PhasedBackoffWaitStrategy implements WaitStrategy {
    private static final int SPIN_TRIES;
    private final WaitStrategy fallbackStrategy;
    private final long spinTimeoutNanos;
    private final long yieldTimeoutNanos;

    public PhasedBackoffWaitStrategy(long v, long v1, TimeUnit timeUnit0, WaitStrategy waitStrategy0) {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public void signalAllWhenBlocking() {
    }

    @Override  // com.lmax.disruptor.WaitStrategy
    public long waitFor(long v, Sequence sequence0, Sequence sequence1, SequenceBarrier sequenceBarrier0) throws AlertException, InterruptedException, TimeoutException {
    }

    public static PhasedBackoffWaitStrategy withLiteLock(long v, long v1, TimeUnit timeUnit0) {
        return new PhasedBackoffWaitStrategy(v, v1, timeUnit0, new LiteBlockingWaitStrategy());
    }

    public static PhasedBackoffWaitStrategy withLock(long v, long v1, TimeUnit timeUnit0) {
    }

    public static PhasedBackoffWaitStrategy withSleep(long v, long v1, TimeUnit timeUnit0) {
    }
}

