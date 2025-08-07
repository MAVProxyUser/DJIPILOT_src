package dji.thirdparty.rx.internal.util.atomic;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscLinkedArrayQueue implements Queue {
    private static final Object HAS_NEXT;
    static final int MAX_LOOK_AHEAD_STEP;
    protected AtomicReferenceArray consumerBuffer;
    protected final AtomicLong consumerIndex;
    protected int consumerMask;
    protected AtomicReferenceArray producerBuffer;
    protected final AtomicLong producerIndex;
    protected long producerLookAhead;
    protected int producerLookAheadStep;
    protected int producerMask;

    static {
    }

    public SpscLinkedArrayQueue(int v) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    private void adjustLookAheadStep(int v) {
    }

    private static int calcDirectOffset(int v) {
    }

    private static int calcWrappedOffset(long v, int v1) {
        return SpscLinkedArrayQueue.calcDirectOffset(((int)v) & v1);
    }

    @Override
    public void clear() {
        while(this.poll() != null || !this.isEmpty()) {
        }
    }

    @Override
    public boolean contains(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean containsAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Object element() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public final Iterator iterator() {
    }

    private long lpConsumerIndex() {
    }

    private long lpProducerIndex() {
        return this.producerIndex.get();
    }

    private long lvConsumerIndex() {
    }

    private static Object lvElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    private AtomicReferenceArray lvNext(AtomicReferenceArray atomicReferenceArray0) {
    }

    private long lvProducerIndex() {
    }

    private Object newBufferPeek(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
        this.consumerBuffer = atomicReferenceArray0;
        return SpscLinkedArrayQueue.lvElement(atomicReferenceArray0, SpscLinkedArrayQueue.calcWrappedOffset(v, v1));
    }

    private Object newBufferPoll(AtomicReferenceArray atomicReferenceArray0, long v, int v1) {
    }

    @Override
    public final boolean offer(Object object0) {
    }

    public boolean offer(Object object0, Object object1) {
    }

    @Override
    public final Object peek() {
    }

    @Override
    public final Object poll() {
    }

    @Override
    public Object remove() {
        throw new UnsupportedOperationException();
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
    }

    @Override
    public final int size() {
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

