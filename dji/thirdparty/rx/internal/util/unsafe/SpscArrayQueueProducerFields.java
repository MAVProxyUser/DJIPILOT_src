package dji.thirdparty.rx.internal.util.unsafe;

abstract class SpscArrayQueueProducerFields extends SpscArrayQueueL1Pad {
    protected static final long P_INDEX_OFFSET;
    protected long producerIndex;
    protected long producerLookAhead;

    static {
    }

    public SpscArrayQueueProducerFields(int v) {
        super(v);
    }
}

