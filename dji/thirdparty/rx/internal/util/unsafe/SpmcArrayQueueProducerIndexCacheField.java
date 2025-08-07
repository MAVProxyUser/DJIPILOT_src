package dji.thirdparty.rx.internal.util.unsafe;

abstract class SpmcArrayQueueProducerIndexCacheField extends SpmcArrayQueueMidPad {
    private volatile long producerIndexCache;

    public SpmcArrayQueueProducerIndexCacheField(int v) {
    }

    protected final long lvProducerIndexCache() {
    }

    protected final void svProducerIndexCache(long v) {
    }
}

