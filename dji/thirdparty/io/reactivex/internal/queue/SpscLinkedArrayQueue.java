package dji.thirdparty.io.reactivex.internal.queue;

import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscLinkedArrayQueue implements SimplePlainQueue {
    private static final Object HAS_NEXT;
    static final int MAX_LOOK_AHEAD_STEP;
    AtomicReferenceArray consumerBuffer;
    final AtomicLong consumerIndex;
    final int consumerMask;
    AtomicReferenceArray producerBuffer;
    final AtomicLong producerIndex;
    long producerLookAhead;
    int producerLookAheadStep;
    final int producerMask;

    static {
    }

    public SpscLinkedArrayQueue(int v) {
    }

    private void adjustLookAheadStep(int v) {
    }

    private static int calcDirectOffset(int v) {
    }

    private static int calcWrappedOffset(long v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.lvProducerIndex() == this.lvConsumerIndex();
    }

    private long lpConsumerIndex() {
    }

    private long lpProducerIndex() {
    }

    private long lvConsumerIndex() {
    }

    private static Object lvElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    private AtomicReferenceArray lvNext(AtomicReferenceArray atomicReferenceArray0) {
    }

    private long lvProducerIndex() {
        return this.producerIndex.get();
    }

    private Object newBufferPeek(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
        this.consumerBuffer = atomicReferenceArray0;
        return SpscLinkedArrayQueue.lvElement(atomicReferenceArray0, SpscLinkedArrayQueue.calcWrappedOffset(v, v1));
    }

    private Object newBufferPoll(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    public Object peek() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue
    public Object poll() {
    }

    private void resize(AtomicReferenceArray atomicReferenceArray0, long v, int v1, Object object0, long v2) {
    }

    public int size() {
    }

    private void soConsumerIndex(long v) {
        this.consumerIndex.lazySet(v);
    }

    private static void soElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
    }

    private void soNext(AtomicReferenceArray atomicReferenceArray0, AtomicReferenceArray atomicReferenceArray1) {
    }

    private void soProducerIndex(long v) {
        this.producerIndex.lazySet(v);
    }

    private boolean writeToQueue(AtomicReferenceArray atomicReferenceArray0, Object object0, long v, int v1) {
    }
}

