package com.lmax.disruptor.dsl;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.Sequence;
import com.lmax.disruptor.SequenceBarrier;
import java.util.concurrent.Executor;

class EventProcessorInfo implements ConsumerInfo {
    private final SequenceBarrier barrier;
    private boolean endOfChain;
    private final EventProcessor eventprocessor;
    private final EventHandler handler;

    EventProcessorInfo(EventProcessor eventProcessor0, EventHandler eventHandler0, SequenceBarrier sequenceBarrier0) {
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public SequenceBarrier getBarrier() {
    }

    public EventProcessor getEventProcessor() {
    }

    public EventHandler getHandler() {
        return this.handler;
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public Sequence[] getSequences() {
        return new Sequence[]{this.eventprocessor.getSequence()};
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
    }

    @Override  // com.lmax.disruptor.dsl.ConsumerInfo
    public void start(Executor executor0) {
    }
}

