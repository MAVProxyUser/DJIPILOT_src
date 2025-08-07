package dji.thirdparty.io.reactivex.internal.queue;

import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscArrayQueue extends AtomicReferenceArray implements SimplePlainQueue {
    private static final Integer MAX_LOOK_AHEAD_STEP;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;
    private static final long serialVersionUID;

    static {
    }

    public SpscArrayQueue(int v) {
    }

    int calcElementOffset(long v) {
    }

    int calcElementOffset(long v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    Object lvElement(int v) {
        return this.get(v);
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue
    public Object poll() {
    }

    void soConsumerIndex(long v) {
        this.consumerIndex.lazySet(v);
    }

    void soElement(int v, Object object0) {
    }

    void soProducerIndex(long v) {
        this.producerIndex.lazySet(v);
    }
}

