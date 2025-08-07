package dji.thirdparty.rx.internal.util.unsafe;

abstract class SpmcArrayQueueProducerField extends SpmcArrayQueueL1Pad {
    protected static final long P_INDEX_OFFSET;
    private volatile long producerIndex;

    static {
        SpmcArrayQueueProducerField.P_INDEX_OFFSET = UnsafeAccess.addressOf(SpmcArrayQueueProducerField.class, "producerIndex");
    }

    public SpmcArrayQueueProducerField(int v) {
    }

    protected final long lvProducerIndex() {
    }

    protected final void soTail(long v) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, SpmcArrayQueueProducerField.P_INDEX_OFFSET, v);
    }
}

