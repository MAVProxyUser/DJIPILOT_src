package com.lmax.disruptor;

import com.lmax.disruptor.util.Util;
import java.util.concurrent.locks.LockSupport;

public final class SingleProducerSequencer extends SingleProducerSequencerFields {
    protected long p1;
    protected long p2;
    protected long p3;
    protected long p4;
    protected long p5;
    protected long p6;
    protected long p7;

    public SingleProducerSequencer(int v, WaitStrategy waitStrategy0) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public void claim(long v) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public long getHighestPublishedSequence(long v, long v1) {
    }

    private boolean hasAvailableCapacity(int v, boolean z) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public boolean hasAvailableCapacity(int v) {
    }

    @Override  // com.lmax.disruptor.Sequencer
    public boolean isAvailable(long v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next() {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next(int v) {
        long v4;
        if(v >= 1) {
            long v1 = this.nextValue;
            long v2 = ((long)v) + v1;
            long v3 = v2 - ((long)this.bufferSize);
            if(v3 > this.cachedValue || this.cachedValue > v1) {
                this.cursor.setVolatile(v1);
                while(true) {
                    v4 = Util.getMinimumSequence(this.gatingSequences, v1);
                    if(v3 <= v4) {
                        break;
                    }
                    LockSupport.parkNanos(1L);
                }
                this.cachedValue = v4;
            }
            this.nextValue = v2;
            return v2;
        }
        throw new IllegalArgumentException("n must be > 0");
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v, long v1) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long remainingCapacity() {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext() throws InsufficientCapacityException {
        return this.tryNext(1);
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext(int v) throws InsufficientCapacityException {
    }
}

