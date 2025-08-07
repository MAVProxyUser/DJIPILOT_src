package com.lmax.disruptor;

import sun.misc.Unsafe;

public final class MultiProducerSequencer extends AbstractSequencer {
    private static final long BASE;
    private static final long SCALE;
    private static final Unsafe UNSAFE;
    private final int[] availableBuffer;
    private final Sequence gatingSequenceCache;
    private final int indexMask;
    private final int indexShift;

    static {
    }

    public MultiProducerSequencer(int v, WaitStrategy waitStrategy0) {
    }

    private int calculateAvailabilityFlag(long v) {
    }

    private int calculateIndex(long v) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public void claim(long v) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public long getHighestPublishedSequence(long v, long v1) {
    }

    private boolean hasAvailableCapacity(Sequence[] arr_sequence, int v, long v1) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public boolean hasAvailableCapacity(int v) {
    }

    private void initialiseAvailableBuffer() {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public boolean isAvailable(long v) {
        return MultiProducerSequencer.UNSAFE.getIntVolatile(this.availableBuffer, ((long)this.calculateIndex(v)) * MultiProducerSequencer.SCALE + MultiProducerSequencer.BASE) == this.calculateAvailabilityFlag(v);
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next() {
        return this.next(1);
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next(int v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v) {
        this.setAvailable(v);
        this.waitStrategy.signalAllWhenBlocking();
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v, long v1) {
        while(v <= v1) {
            this.setAvailable(v);
            ++v;
        }
        this.waitStrategy.signalAllWhenBlocking();
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long remainingCapacity() {
    }

    private void setAvailable(long v) {
    }

    private void setAvailableBufferValue(int v, int v1) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext() throws InsufficientCapacityException {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext(int v) throws InsufficientCapacityException {
    }
}

