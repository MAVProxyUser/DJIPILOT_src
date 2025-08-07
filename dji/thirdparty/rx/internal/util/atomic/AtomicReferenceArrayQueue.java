package dji.thirdparty.rx.internal.util.atomic;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

abstract class AtomicReferenceArrayQueue extends AbstractQueue {
    protected final AtomicReferenceArray buffer;
    protected final int mask;

    public AtomicReferenceArrayQueue(int v) {
    }

    protected final int calcElementOffset(long v) {
    }

    protected final int calcElementOffset(long v, int v1) {
        return ((int)v) & v1;
    }

    @Override
    public void clear() {
    }

    @Override
    public Iterator iterator() {
    }

    protected final Object lpElement(int v) {
    }

    protected final Object lpElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    protected final Object lvElement(int v) {
        return this.lvElement(this.buffer, v);
    }

    protected final Object lvElement(AtomicReferenceArray atomicReferenceArray0, int v) {
    }

    protected final void soElement(int v, Object object0) {
    }

    protected final void soElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
        atomicReferenceArray0.lazySet(v, object0);
    }

    protected final void spElement(int v, Object object0) {
    }

    protected final void spElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
    }

    protected final void svElement(AtomicReferenceArray atomicReferenceArray0, int v, Object object0) {
    }
}

