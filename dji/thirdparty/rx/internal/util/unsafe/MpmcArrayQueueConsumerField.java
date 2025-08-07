package dji.thirdparty.rx.internal.util.unsafe;

abstract class MpmcArrayQueueConsumerField extends MpmcArrayQueueL2Pad {
    private static final long C_INDEX_OFFSET;
    private volatile long consumerIndex;

    static {
        MpmcArrayQueueConsumerField.C_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueConsumerField.class, "consumerIndex");
    }

    public MpmcArrayQueueConsumerField(int v) {
        super(v);
    }

    protected final boolean casConsumerIndex(long v, long v1) {
    }

    protected final long lvConsumerIndex() {
    }
}

