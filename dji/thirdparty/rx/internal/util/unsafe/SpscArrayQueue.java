package dji.thirdparty.rx.internal.util.unsafe;

public final class SpscArrayQueue extends SpscArrayQueueL3Pad {
    public SpscArrayQueue(int v) {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean isEmpty() {
    }

    private long lvConsumerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, SpscArrayQueue.C_INDEX_OFFSET);
    }

    private long lvProducerIndex() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object peek() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object poll() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public int size() {
    }

    private void soConsumerIndex(long v) {
    }

    private void soProducerIndex(long v) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, SpscArrayQueue.P_INDEX_OFFSET, v);
    }
}

