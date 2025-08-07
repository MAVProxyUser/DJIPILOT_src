package dji.thirdparty.rx.internal.util.unsafe;

abstract class SpmcArrayQueueConsumerField extends SpmcArrayQueueL2Pad {
    protected static final long C_INDEX_OFFSET;
    private volatile long consumerIndex;

    static {
    }

    public SpmcArrayQueueConsumerField(int v) {
        super(v);
    }

    protected final boolean casHead(long v, long v1) {
    }

    protected final long lvConsumerIndex() {
    }
}

