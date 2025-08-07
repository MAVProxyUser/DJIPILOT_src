package com.lmax.disruptor.dsl;

import com.lmax.disruptor.BatchEventProcessor;
import com.lmax.disruptor.EventFactory;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.EventTranslator;
import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.EventTranslatorThreeArg;
import com.lmax.disruptor.EventTranslatorTwoArg;
import com.lmax.disruptor.ExceptionHandler;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.Sequence;
import com.lmax.disruptor.SequenceBarrier;
import com.lmax.disruptor.TimeoutException;
import com.lmax.disruptor.WaitStrategy;
import com.lmax.disruptor.WorkHandler;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class Disruptor {
    private final ConsumerRepository consumerRepository;
    private ExceptionHandler exceptionHandler;
    private final Executor executor;
    private final RingBuffer ringBuffer;
    private final AtomicBoolean started;

    public Disruptor(EventFactory eventFactory0, int v, Executor executor0) {
    }

    public Disruptor(EventFactory eventFactory0, int v, Executor executor0, ProducerType producerType0, WaitStrategy waitStrategy0) {
    }

    public Disruptor(EventFactory eventFactory0, int v, ThreadFactory threadFactory0) {
    }

    public Disruptor(EventFactory eventFactory0, int v, ThreadFactory threadFactory0, ProducerType producerType0, WaitStrategy waitStrategy0) {
    }

    private Disruptor(RingBuffer ringBuffer0, Executor executor0) {
    }

    public EventHandlerGroup after(EventHandler[] arr_eventHandler) {
    }

    public EventHandlerGroup after(EventProcessor[] arr_eventProcessor) {
    }

    private void checkNotStarted() {
    }

    private void checkOnlyStartedOnce() {
    }

    EventHandlerGroup createEventProcessors(Sequence[] arr_sequence, EventHandler[] arr_eventHandler) {
        this.checkNotStarted();
        Sequence[] arr_sequence1 = new Sequence[arr_eventHandler.length];
        SequenceBarrier sequenceBarrier0 = this.ringBuffer.newBarrier(arr_sequence);
        for(int v = 0; v < arr_eventHandler.length; ++v) {
            EventHandler eventHandler0 = arr_eventHandler[v];
            BatchEventProcessor batchEventProcessor0 = new BatchEventProcessor(this.ringBuffer, sequenceBarrier0, eventHandler0);
            ExceptionHandler exceptionHandler0 = this.exceptionHandler;
            if(exceptionHandler0 != null) {
                batchEventProcessor0.setExceptionHandler(exceptionHandler0);
            }
            this.consumerRepository.add(batchEventProcessor0, eventHandler0, sequenceBarrier0);
            arr_sequence1[v] = batchEventProcessor0.getSequence();
        }
        this.updateGatingSequencesForNextInChain(arr_sequence, arr_sequence1);
        return new EventHandlerGroup(this, this.consumerRepository, arr_sequence1);
    }

    EventHandlerGroup createEventProcessors(Sequence[] arr_sequence, EventProcessorFactory[] arr_eventProcessorFactory) {
    }

    EventHandlerGroup createWorkerPool(Sequence[] arr_sequence, WorkHandler[] arr_workHandler) {
    }

    public Object get(long v) {
    }

    public SequenceBarrier getBarrierFor(EventHandler eventHandler0) {
    }

    public long getBufferSize() {
    }

    public long getCursor() {
    }

    public RingBuffer getRingBuffer() {
    }

    public long getSequenceValueFor(EventHandler eventHandler0) {
        return this.consumerRepository.getSequenceFor(eventHandler0).get();
    }

    public void halt() {
    }

    public EventHandlerGroup handleEventsWith(EventHandler[] arr_eventHandler) {
    }

    public EventHandlerGroup handleEventsWith(EventProcessor[] arr_eventProcessor) {
    }

    public EventHandlerGroup handleEventsWith(EventProcessorFactory[] arr_eventProcessorFactory) {
    }

    public EventHandlerGroup handleEventsWithWorkerPool(WorkHandler[] arr_workHandler) {
    }

    public ExceptionHandlerSetting handleExceptionsFor(EventHandler eventHandler0) {
    }

    public void handleExceptionsWith(ExceptionHandler exceptionHandler0) {
    }

    private boolean hasBacklog() {
    }

    public void publishEvent(EventTranslator eventTranslator0) {
    }

    public void publishEvent(EventTranslatorOneArg eventTranslatorOneArg0, Object object0) {
    }

    public void publishEvent(EventTranslatorThreeArg eventTranslatorThreeArg0, Object object0, Object object1, Object object2) {
    }

    public void publishEvent(EventTranslatorTwoArg eventTranslatorTwoArg0, Object object0, Object object1) {
    }

    public void publishEvents(EventTranslatorOneArg eventTranslatorOneArg0, Object[] arr_object) {
    }

    public void setDefaultExceptionHandler(ExceptionHandler exceptionHandler0) {
    }

    public void shutdown() {
    }

    public void shutdown(long v, TimeUnit timeUnit0) throws TimeoutException {
    }

    public RingBuffer start() {
    }

    @Override
    public String toString() {
    }

    private void updateGatingSequencesForNextInChain(Sequence[] arr_sequence, Sequence[] arr_sequence1) {
        if(arr_sequence1.length > 0) {
            this.ringBuffer.addGatingSequences(arr_sequence1);
            for(int v = 0; v < arr_sequence.length; ++v) {
                this.ringBuffer.removeGatingSequence(arr_sequence[v]);
            }
            this.consumerRepository.unMarkEventProcessorsAsEndOfChain(arr_sequence);
        }
    }
}

