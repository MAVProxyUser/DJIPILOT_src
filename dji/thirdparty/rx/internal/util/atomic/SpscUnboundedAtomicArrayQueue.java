package dji.thirdparty.rx.internal.util.atomic;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscUnboundedAtomicArrayQueue implements Queue {
    static final AtomicLongFieldUpdater CONSUMER_INDEX;
    private static final Object HAS_NEXT;
    static final int MAX_LOOK_AHEAD_STEP;
    static final AtomicLongFieldUpdater PRODUCER_INDEX;
    protected AtomicReferenceArray consumerBuffer;
    protected volatile long consumerIndex;
    protected int consumerMask;
    protected AtomicReferenceArray producerBuffer;
    protected volatile long producerIndex;
    protected long producerLookAhead;
    protected int producerLookAheadStep;
    protected int producerMask;

    static {
    }

    public SpscUnboundedAtomicArrayQueue(int v) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    private void adjustLookAheadStep(int v) {
    }

    private static int calcDirectOffset(int v) {
    }

    private static int calcWrappedOffset(long v, int v1) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    @Override
    public Object element() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isEmpty() {
        return this.lvProducerIndex() == this.lvConsumerIndex();
    }

    @Override
    public final Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    private long lpConsumerIndex() {
    }

    private long lpProducerIndex() {
    }

    private long lvConsumerIndex() {
        return this.consumerIndex;
    }

    private static Object lvElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    private AtomicReferenceArray lvNext(AtomicReferenceArray atomicReferenceArray0) {
    }

    private long lvProducerIndex() {
    }

    private Object newBufferPeek(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    private Object newBufferPoll(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    @Override
    public final boolean offer(Object object0) {
    }

    @Override
    public final Object peek() {
    }

    @Override
    public final Object poll() {
    }

    @Override
    public Object remove() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    private void resize(AtomicReferenceArray atomicReferenceArray0, long v, int v1, Object object0, long v2) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int size() {
        long v2;
        long v1;
        for(long v = this.lvConsumerIndex(); true; v = v2) {
            v1 = this.lvProducerIndex();
            v2 = this.lvConsumerIndex();
            if(v == v2) {
                break;
            }
        }
        return (int)(v1 - v2);
    }

    private void soConsumerIndex(long v) {
    }

    private static void soElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
    }

    private void soNext(AtomicReferenceArray atomicReferenceArray0, AtomicReferenceArray atomicReferenceArray1) {
    }

    private void soProducerIndex(long v) {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    private boolean writeToQueue(AtomicReferenceArray atomicReferenceArray0, Object object0, long v, int v1) {
    }
}

