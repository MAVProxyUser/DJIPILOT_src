package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class AbstractSequencer implements Sequencer {
    private static final AtomicReferenceFieldUpdater SEQUENCE_UPDATER;
    protected final int bufferSize;
    protected final Sequence cursor;
    protected volatile Sequence[] gatingSequences;
    protected final WaitStrategy waitStrategy;

    static {
        AbstractSequencer.SEQUENCE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(AbstractSequencer.class, Sequence[].class, "gatingSequences");
    }

    public AbstractSequencer(int v, WaitStrategy waitStrategy0) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public final void addGatingSequences(Sequence[] arr_sequence) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public final int getBufferSize() {
    }

    @Override  // com.lmax.disruptor.Cursored
    public final long getCursor() {
        return this.cursor.get();
    }

    @Override  // com.lmax.disruptor.Sequencer
    public long getMinimumSequence() {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public SequenceBarrier newBarrier(Sequence[] arr_sequence) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public EventPoller newPoller(DataProvider dataProvider0, Sequence[] arr_sequence) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public boolean removeGatingSequence(Sequence sequence0) {
    }

    @Override
    public String toString() {
    }
}

