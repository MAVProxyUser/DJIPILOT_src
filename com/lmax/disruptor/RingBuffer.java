package com.lmax.disruptor;

import com.lmax.disruptor.dsl.ProducerType;

public final class RingBuffer extends RingBufferFields implements Cursored, EventSequencer, EventSink {
    public static final long INITIAL_CURSOR_VALUE;
    protected long p1;
    protected long p2;
    protected long p3;
    protected long p4;
    protected long p5;
    protected long p6;
    protected long p7;

    RingBuffer(EventFactory eventFactory0, Sequencer sequencer0) {
    }

    public void addGatingSequences(Sequence[] arr_sequence) {
        this.sequencer.addGatingSequences(arr_sequence);
    }

    private void batchOverRuns(Object[] arr_object, int v, int v1) {
    }

    private void checkBatchSizing(int v, int v1) {
        if(v >= 0 && v1 >= 0) {
            if(v1 <= this.bufferSize) {
                return;
            }
            throw new IllegalArgumentException("The ring buffer cannot accommodate " + v1 + " it only has space for " + this.bufferSize + " entities.");
        }
        throw new IllegalArgumentException("Both batchStartsAt and batchSize must be positive but got: batchStartsAt " + v + " and batchSize " + v1);
    }

    private void checkBounds(int v, int v1, Object[][] arr2_object) {
    }

    private void checkBounds(EventTranslator[] arr_eventTranslator, int v, int v1) {
        this.checkBatchSizing(v, v1);
        this.batchOverRuns(arr_eventTranslator, v, v1);
    }

    private void checkBounds(Object[] arr_object, int v, int v1) {
    }

    private void checkBounds(Object[] arr_object, Object[] arr_object1, int v, int v1) {
    }

    private void checkBounds(Object[] arr_object, Object[] arr_object1, Object[] arr_object2, int v, int v1) {
    }

    public Object claimAndGetPreallocated(long v) {
        this.sequencer.claim(v);
        return this.get(v);
    }

    public static RingBuffer create(ProducerType producerType0, EventFactory eventFactory0, int v, WaitStrategy waitStrategy0) {
    }

    public static RingBuffer createMultiProducer(EventFactory eventFactory0, int v) {
    }

    public static RingBuffer createMultiProducer(EventFactory eventFactory0, int v, WaitStrategy waitStrategy0) {
    }

    public static RingBuffer createSingleProducer(EventFactory eventFactory0, int v) {
    }

    public static RingBuffer createSingleProducer(EventFactory eventFactory0, int v, WaitStrategy waitStrategy0) {
    }

    @Override  // com.lmax.disruptor.DataProvider
    public Object get(long v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public int getBufferSize() {
    }

    @Override  // com.lmax.disruptor.Cursored
    public long getCursor() {
        return this.sequencer.getCursor();
    }

    public long getMinimumGatingSequence() {
        return this.sequencer.getMinimumSequence();
    }

    @Override  // com.lmax.disruptor.Sequenced
    public boolean hasAvailableCapacity(int v) {
    }

    public boolean isPublished(long v) {
    }

    public SequenceBarrier newBarrier(Sequence[] arr_sequence) {
    }

    public EventPoller newPoller(Sequence[] arr_sequence) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next() {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long next(int v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public void publish(long v, long v1) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvent(EventTranslator eventTranslator0) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvent(EventTranslatorOneArg eventTranslatorOneArg0, Object object0) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvent(EventTranslatorThreeArg eventTranslatorThreeArg0, Object object0, Object object1, Object object2) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvent(EventTranslatorTwoArg eventTranslatorTwoArg0, Object object0, Object object1) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvent(EventTranslatorVararg eventTranslatorVararg0, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorOneArg eventTranslatorOneArg0, int v, int v1, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorOneArg eventTranslatorOneArg0, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorThreeArg eventTranslatorThreeArg0, int v, int v1, Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        this.checkBounds(arr_object, arr_object1, arr_object2, v, v1);
        this.translateAndPublishBatch(eventTranslatorThreeArg0, arr_object, arr_object1, arr_object2, v, v1, this.sequencer.next(v1));
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorThreeArg eventTranslatorThreeArg0, Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        this.publishEvents(eventTranslatorThreeArg0, 0, arr_object.length, arr_object, arr_object1, arr_object2);
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorTwoArg eventTranslatorTwoArg0, int v, int v1, Object[] arr_object, Object[] arr_object1) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorTwoArg eventTranslatorTwoArg0, Object[] arr_object, Object[] arr_object1) {
        this.publishEvents(eventTranslatorTwoArg0, 0, arr_object.length, arr_object, arr_object1);
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorVararg eventTranslatorVararg0, int v, int v1, Object[][] arr2_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslatorVararg eventTranslatorVararg0, Object[][] arr2_object) {
        this.publishEvents(eventTranslatorVararg0, 0, arr2_object.length, arr2_object);
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslator[] arr_eventTranslator) {
        this.publishEvents(arr_eventTranslator, 0, arr_eventTranslator.length);
    }

    @Override  // com.lmax.disruptor.EventSink
    public void publishEvents(EventTranslator[] arr_eventTranslator, int v, int v1) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long remainingCapacity() {
    }

    public boolean removeGatingSequence(Sequence sequence0) {
    }

    public void resetTo(long v) {
    }

    @Override
    public String toString() {
    }

    private void translateAndPublish(EventTranslator eventTranslator0, long v) {
    }

    private void translateAndPublish(EventTranslatorOneArg eventTranslatorOneArg0, long v, Object object0) {
        try {
            eventTranslatorOneArg0.translateTo(this.get(v), v, object0);
        }
        catch(Throwable throwable0) {
            this.sequencer.publish(v);
            throw throwable0;
        }
        this.sequencer.publish(v);
    }

    private void translateAndPublish(EventTranslatorThreeArg eventTranslatorThreeArg0, long v, Object object0, Object object1, Object object2) {
    }

    private void translateAndPublish(EventTranslatorTwoArg eventTranslatorTwoArg0, long v, Object object0, Object object1) {
    }

    private void translateAndPublish(EventTranslatorVararg eventTranslatorVararg0, long v, Object[] arr_object) {
    }

    private void translateAndPublishBatch(EventTranslatorOneArg eventTranslatorOneArg0, Object[] arr_object, int v, int v1, long v2) {
    }

    private void translateAndPublishBatch(EventTranslatorThreeArg eventTranslatorThreeArg0, Object[] arr_object, Object[] arr_object1, Object[] arr_object2, int v, int v1, long v2) {
    }

    private void translateAndPublishBatch(EventTranslatorTwoArg eventTranslatorTwoArg0, Object[] arr_object, Object[] arr_object1, int v, int v1, long v2) {
    }

    private void translateAndPublishBatch(EventTranslatorVararg eventTranslatorVararg0, int v, int v1, long v2, Object[][] arr2_object) {
    }

    private void translateAndPublishBatch(EventTranslator[] arr_eventTranslator, int v, int v1, long v2) {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext() throws InsufficientCapacityException {
    }

    @Override  // com.lmax.disruptor.Sequenced
    public long tryNext(int v) throws InsufficientCapacityException {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvent(EventTranslator eventTranslator0) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvent(EventTranslatorOneArg eventTranslatorOneArg0, Object object0) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvent(EventTranslatorThreeArg eventTranslatorThreeArg0, Object object0, Object object1, Object object2) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvent(EventTranslatorTwoArg eventTranslatorTwoArg0, Object object0, Object object1) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvent(EventTranslatorVararg eventTranslatorVararg0, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorOneArg eventTranslatorOneArg0, int v, int v1, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorOneArg eventTranslatorOneArg0, Object[] arr_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorThreeArg eventTranslatorThreeArg0, int v, int v1, Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorThreeArg eventTranslatorThreeArg0, Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        return this.tryPublishEvents(eventTranslatorThreeArg0, 0, arr_object.length, arr_object, arr_object1, arr_object2);
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorTwoArg eventTranslatorTwoArg0, int v, int v1, Object[] arr_object, Object[] arr_object1) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorTwoArg eventTranslatorTwoArg0, Object[] arr_object, Object[] arr_object1) {
        return this.tryPublishEvents(eventTranslatorTwoArg0, 0, arr_object.length, arr_object, arr_object1);
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorVararg eventTranslatorVararg0, int v, int v1, Object[][] arr2_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslatorVararg eventTranslatorVararg0, Object[][] arr2_object) {
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslator[] arr_eventTranslator) {
        return this.tryPublishEvents(arr_eventTranslator, 0, arr_eventTranslator.length);
    }

    @Override  // com.lmax.disruptor.EventSink
    public boolean tryPublishEvents(EventTranslator[] arr_eventTranslator, int v, int v1) {
    }

    class com.lmax.disruptor.RingBuffer.1 {
        static final int[] $SwitchMap$com$lmax$disruptor$dsl$ProducerType;

        static {
        }
    }

}

