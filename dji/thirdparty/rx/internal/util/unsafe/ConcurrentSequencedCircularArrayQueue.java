package dji.thirdparty.rx.internal.util.unsafe;

public abstract class ConcurrentSequencedCircularArrayQueue extends ConcurrentCircularArrayQueue {
    private static final long ARRAY_BASE;
    private static final int ELEMENT_SHIFT;
    protected final long[] sequenceBuffer;

    static {
    }

    public ConcurrentSequencedCircularArrayQueue(int v) {
    }

    protected final long calcSequenceOffset(long v) {
    }

    protected final long lvSequence(long[] arr_v, long v) {
    }

    protected final void soSequence(long[] arr_v, long v, long v1) {
    }
}

