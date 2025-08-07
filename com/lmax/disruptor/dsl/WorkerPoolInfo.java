package com.lmax.disruptor.dsl;

import com.lmax.disruptor.Sequence;
import com.lmax.disruptor.SequenceBarrier;
import com.lmax.disruptor.WorkerPool;
import java.util.concurrent.Executor;

class WorkerPoolInfo implements ConsumerInfo {
    private boolean endOfChain;
    private final SequenceBarrier sequenceBarrier;
    private final WorkerPool workerPool;

    WorkerPoolInfo(WorkerPool workerPool0, SequenceBarrier sequenceBarrier0) {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public SequenceBarrier getBarrier() {
        return this.sequenceBarrier;
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public Sequence[] getSequences() {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public void halt() {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public boolean isEndOfChain() {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public boolean isRunning() {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public void markAsUsedInBarrier() {
        this.endOfChain = false;
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public void start(Executor executor0) {
    }
}

