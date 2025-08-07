package dji.thirdparty.rx.internal.util.atomic;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

public final class SpscAtomicArrayQueue extends AtomicReferenceArrayQueue {
    private static final Integer MAX_LOOK_AHEAD_STEP;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final AtomicLong producerIndex;
    protected long producerLookAhead;

    static {
    }

    public SpscAtomicArrayQueue(int v) {
    }

    @Override  // dji.thirdparty.rx.internal.util.atomic.AtomicReferenceArrayQueue
    public void clear() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.rx.internal.util.atomic.AtomicReferenceArrayQueue
    public Iterator iterator() {
    }

    private long lvConsumerIndex() {
    }

    private long lvProducerIndex() {
    }

    @Override
    public boolean offer(Object object0) {
    }

    @Override
    public Object peek() {
        return this.lvElement(this.calcElementOffset(this.consumerIndex.get()));
    }

    @Override
    public Object poll() {
    }

    @Override
    public int size() {
    }

    private void soConsumerIndex(long v) {
    }

    private void soProducerIndex(long v) {
        this.producerIndex.lazySet(v);
    }
}

