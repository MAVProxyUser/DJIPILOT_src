package com.lmax.disruptor;

public interface WaitStrategy {
    void signalAllWhenBlocking();

    long waitFor(long arg1, Sequence arg2, Sequence arg3, SequenceBarrier arg4) throws AlertException, InterruptedException, TimeoutException;
}

