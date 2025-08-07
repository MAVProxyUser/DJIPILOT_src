package dji.thirdparty.rx.internal.util.atomic;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscExactAtomicArrayQueue extends AtomicReferenceArray implements Queue {
    static final AtomicLongFieldUpdater CONSUMER_INDEX;
    static final AtomicLongFieldUpdater PRODUCER_INDEX;
    final int capacitySkip;
    volatile long consumerIndex;
    final int mask;
    volatile long producerIndex;
    private static final long serialVersionUID;

    static {
        SpscExactAtomicArrayQueue.PRODUCER_INDEX = AtomicLongFieldUpdater.newUpdater(SpscExactAtomicArrayQueue.class, "producerIndex");
        SpscExactAtomicArrayQueue.CONSUMER_INDEX = AtomicLongFieldUpdater.newUpdater(SpscExactAtomicArrayQueue.class, "consumerIndex");
    }

    public SpscExactAtomicArrayQueue(int v) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
        while(this.poll() != null || !this.isEmpty()) {
        }
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    @Override
    public Object element() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean offer(Object object0) {
    }

    @Override
    public Object peek() {
    }

    @Override
    public Object poll() {
    }

    @Override
    public Object remove() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override
    public int size() {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }
}

