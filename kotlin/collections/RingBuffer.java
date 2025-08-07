package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

final class RingBuffer extends AbstractList implements RandomAccess {
    private final Object[] buffer;
    private final int capacity;
    private int size;
    private int startIndex;

    public RingBuffer(int v) {
    }

    public RingBuffer(Object[] arr_object, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
        return ringBuffer0.startIndex;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0, int v) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
    }

    public final RingBuffer XY(int v) {
        int v1 = RangesKt.eB(this.capacity + (this.capacity >> 1) + 1, v);
        if(this.startIndex == 0) {
            Object[] arr_object = Arrays.copyOf(this.buffer, v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_object, "java.util.Arrays.copyOf(this, newSize)");
            return new RingBuffer(arr_object, this.size());
        }
        return new RingBuffer(this.toArray(new Object[v1]), this.size());
    }

    public final void XZ(int v) {
    }

    public final void add(Object object0) {
        if(!this.isFull()) {
            this.buffer[(this.startIndex + this.size()) % RingBuffer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)] = object0;
            this.size = this.size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    private final int eg(int v, int v1) {
    }

    @Override  // kotlin.collections.AbstractList
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public int getSize() {
    }

    public final boolean isFull() {
        return this.size() == this.capacity;
    }

    @Override  // kotlin.collections.AbstractList
    public Iterator iterator() {
    }

    @Override  // kotlin.collections.AbstractCollection
    public Object[] toArray() {
    }

    @Override  // kotlin.collections.AbstractCollection
    public Object[] toArray(Object[] arr_object) {
    }
}

