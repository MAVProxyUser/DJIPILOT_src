package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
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

    private AtomicReferenceArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    private void adjustLookAheadStep(int v) {
    }

    private static int calcDirectOffset(int v) {
        return v;
    }

    private static int calcWrappedOffset(long v, int v1) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    private long lpConsumerIndex() {
    }

    private long lpProducerIndex() {
    }

    private long lvConsumerIndex() {
        return this.consumerIndex.get();
    }

    private static Object lvElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    private long lvProducerIndex() {
    }

    private Object newBufferPeek(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    private Object newBufferPoll(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
        AtomicReferenceArray atomicReferenceArray0 = this.producerBuffer;
        long v = this.lvProducerIndex();
        int v1 = this.producerMask;
        if(SpscLinkedArrayQueue.lvElement(atomicReferenceArray0, SpscLinkedArrayQueue.calcWrappedOffset(2L + v, v1)) == null) {
            int v2 = SpscLinkedArrayQueue.calcWrappedOffset(v, v1);
            SpscLinkedArrayQueue.soElement(atomicReferenceArray0, v2 + 1, object1);
            SpscLinkedArrayQueue.soElement(atomicReferenceArray0, v2, object0);
            this.soProducerIndex(2L + v);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray1 = new AtomicReferenceArray(atomicReferenceArray0.length());
        this.producerBuffer = atomicReferenceArray1;
        int v3 = SpscLinkedArrayQueue.calcWrappedOffset(v, v1);
        SpscLinkedArrayQueue.soElement(atomicReferenceArray1, v3 + 1, object1);
        SpscLinkedArrayQueue.soElement(atomicReferenceArray1, v3, object0);
        this.soNext(atomicReferenceArray0, atomicReferenceArray1);
        SpscLinkedArrayQueue.soElement(atomicReferenceArray0, v3, SpscLinkedArrayQueue.HAS_NEXT);
        this.soProducerIndex(2L + v);
        return true;
    }

    public Object peek() {
    }

    @Override  // io.reactivex.internal.fuseable.SimplePlainQueue
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray0 = this.consumerBuffer;
        long v = this.lpConsumerIndex();
        int v1 = this.consumerMask;
        int v2 = SpscLinkedArrayQueue.calcWrappedOffset(v, v1);
        Object object0 = SpscLinkedArrayQueue.lvElement(atomicReferenceArray0, v2);
        int v3 = object0 == SpscLinkedArrayQueue.HAS_NEXT ? 1 : 0;
        if(object0 != null && v3 == 0) {
            SpscLinkedArrayQueue.soElement(atomicReferenceArray0, v2, null);
            this.soConsumerIndex(v + 1L);
            return object0;
        }
        return v3 == 0 ? null : this.newBufferPoll(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(atomicReferenceArray0, v1 + 1), v, v1);
    }

    private void resize(AtomicReferenceArray atomicReferenceArray0, long v, int v1, Object object0, long v2) {
    }

    public int size() {
    }

    private void soConsumerIndex(long v) {
    }

    private static void soElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
    }

    private void soNext(AtomicReferenceArray atomicReferenceArray0, AtomicReferenceArray atomicReferenceArray1) {
    }

    private void soProducerIndex(long v) {
    }

    private boolean writeToQueue(AtomicReferenceArray atomicReferenceArray0, Object object0, long v, int v1) {
    }
}

