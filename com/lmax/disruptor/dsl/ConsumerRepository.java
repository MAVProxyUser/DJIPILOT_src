package com.lmax.disruptor.dsl;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.Sequence;
import com.lmax.disruptor.SequenceBarrier;
import com.lmax.disruptor.WorkerPool;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

class ConsumerRepository implements Iterable {
    private final Collection consumerInfos;
    private final Map eventProcessorInfoByEventHandler;
    private final Map eventProcessorInfoBySequence;

    public void add(EventProcessor eventProcessor0) {
        EventProcessorInfo eventProcessorInfo0 = new EventProcessorInfo(eventProcessor0, null, null);
        Sequence sequence0 = eventProcessor0.getSequence();
        this.eventProcessorInfoBySequence.put(sequence0, eventProcessorInfo0);
        this.consumerInfos.add(eventProcessorInfo0);
    }

    public void add(EventProcessor eventProcessor0, EventHandler eventHandler0, SequenceBarrier sequenceBarrier0) {
    }

    public void add(WorkerPool workerPool0, SequenceBarrier sequenceBarrier0) {
    }

    public SequenceBarrier getBarrierFor(EventHandler eventHandler0) {
    }

    public EventProcessor getEventProcessorFor(EventHandler eventHandler0) {
    }

    private ConsumerInfo getEventProcessorInfo(Sequence sequence0) {
    }

    private EventProcessorInfo getEventProcessorInfo(EventHandler eventHandler0) {
    }

    public Sequence[] getLastSequenceInChain(boolean z) {
    }

    public Sequence getSequenceFor(EventHandler eventHandler0) {
        return this.getEventProcessorFor(eventHandler0).getSequence();
    }

    @Override
    public Iterator iterator() {
        return this.consumerInfos.iterator();
    }

    public void unMarkEventProcessorsAsEndOfChain(Sequence[] arr_sequence) {
    }
}

