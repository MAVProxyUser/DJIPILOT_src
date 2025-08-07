package dji.thirdparty.rx.internal.util.unsafe;

abstract class MpmcArrayQueueProducerField extends MpmcArrayQueueL1Pad {
    private static final long P_INDEX_OFFSET;
    private volatile long producerIndex;

    static {
        MpmcArrayQueueProducerField.P_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueProducerField.class, "producerIndex");
    }

    public MpmcArrayQueueProducerField(int v) {
        super(v);
    }

    protected final boolean casProducerIndex(long v, long v1) {
    }

    protected final long lvProducerIndex() {
    }
}

