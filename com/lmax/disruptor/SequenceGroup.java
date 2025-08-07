package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class SequenceGroup extends Sequence {
    private static final AtomicReferenceFieldUpdater SEQUENCE_UPDATER;
    private volatile Sequence[] sequences;

    static {
    }

    public void add(Sequence sequence0) {
    }

    public void addWhileRunning(Cursored cursored0, Sequence sequence0) {
    }

    @Override  // com.lmax.disruptor.Sequence
    public long get() {
    }

    public boolean remove(Sequence sequence0) {
    }

    @Override  // com.lmax.disruptor.Sequence
    public void set(long v) {
    }

    public int size() {
    }
}

