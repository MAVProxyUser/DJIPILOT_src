package dji.thirdparty.rx.internal.util.unsafe;

import java.util.Iterator;

public abstract class ConcurrentCircularArrayQueue extends ConcurrentCircularArrayQueueL0Pad {
    protected static final int BUFFER_PAD;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    protected static final int SPARSE_SHIFT;
    protected final Object[] buffer;
    protected final long mask;

    static {
    }

    public ConcurrentCircularArrayQueue(int v) {
    }

    protected final long calcElementOffset(long v) {
        return this.calcElementOffset(v, this.mask);
    }

    protected final long calcElementOffset(long v, long v1) {
    }

    @Override
    public void clear() {
    }

    @Override
    public Iterator iterator() {
    }

    protected final Object lpElement(long v) {
        return this.lpElement(this.buffer, v);
    }

    protected final Object lpElement(Object[] arr_object, long v) {
    }

    protected final Object lvElement(long v) {
        return this.lvElement(this.buffer, v);
    }

    protected final Object lvElement(Object[] arr_object, long v) {
    }

    protected final void soElement(long v, Object object0) {
    }

    protected final void soElement(Object[] arr_object, long v, Object object0) {
    }

    protected final void spElement(long v, Object object0) {
    }

    protected final void spElement(Object[] arr_object, long v, Object object0) {
    }
}

