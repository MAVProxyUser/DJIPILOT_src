package com.lmax.disruptor.dsl;

import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.Sequence;

public interface EventProcessorFactory {
    EventProcessor createEventProcessor(RingBuffer arg1, Sequence[] arg2);
}

