package com.lmax.disruptor;

import java.util.Arrays;

public final class FixedSequenceGroup extends Sequence {
    private final Sequence[] sequences;

    public FixedSequenceGroup(Sequence[] arr_sequence) {
        this.sequences = (Sequence[])Arrays.copyOf(arr_sequence, arr_sequence.length);
    }

    @Override  // com.lmax.disruptor.Sequence
    public long addAndGet(long v) {
    }

    @Override  // com.lmax.disruptor.Sequence
    public boolean compareAndSet(long v, long v1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.lmax.disruptor.Sequence
    public long get() {
    }

    @Override  // com.lmax.disruptor.Sequence
    public long incrementAndGet() {
    }

    @Override  // com.lmax.disruptor.Sequence
    public void set(long v) {
    }

    @Override  // com.lmax.disruptor.Sequence
    public String toString() {
        return Arrays.toString(this.sequences);
    }
}

