package com.lmax.disruptor.dsl;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.Sequence;
import com.lmax.disruptor.SequenceBarrier;
import com.lmax.disruptor.WorkHandler;

public class EventHandlerGroup {
    private final ConsumerRepository consumerRepository;
    private final Disruptor disruptor;
    private final Sequence[] sequences;

    EventHandlerGroup(Disruptor disruptor0, ConsumerRepository consumerRepository0, Sequence[] arr_sequence) {
    }

    public EventHandlerGroup and(EventHandlerGroup eventHandlerGroup0) {
    }

    public EventHandlerGroup and(EventProcessor[] arr_eventProcessor) {
    }

    public SequenceBarrier asSequenceBarrier() {
        return this.disruptor.getRingBuffer().newBarrier(this.sequences);
    }

    public EventHandlerGroup handleEventsWith(EventHandler[] arr_eventHandler) {
    }

    public EventHandlerGroup handleEventsWith(EventProcessorFactory[] arr_eventProcessorFactory) {
    }

    public EventHandlerGroup handleEventsWithWorkerPool(WorkHandler[] arr_workHandler) {
    }

    public EventHandlerGroup then(EventHandler[] arr_eventHandler) {
    }

    public EventHandlerGroup then(EventProcessorFactory[] arr_eventProcessorFactory) {
        return this.handleEventsWith(arr_eventProcessorFactory);
    }

    public EventHandlerGroup thenHandleEventsWithWorkerPool(WorkHandler[] arr_workHandler) {
    }
}

