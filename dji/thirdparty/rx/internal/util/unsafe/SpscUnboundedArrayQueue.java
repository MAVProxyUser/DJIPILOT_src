package dji.thirdparty.rx.internal.util.unsafe;

import java.lang.reflect.Field;
import java.util.Iterator;

public class SpscUnboundedArrayQueue extends SpscUnboundedArrayQueueConsumerField implements QueueProgressIndicators {
    private static final long C_INDEX_OFFSET;
    private static final Object HAS_NEXT;
    static final int MAX_LOOK_AHEAD_STEP;
    private static final long P_INDEX_OFFSET;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;

    static {
        SpscUnboundedArrayQueue.MAX_LOOK_AHEAD_STEP = 0x1000;
        SpscUnboundedArrayQueue.HAS_NEXT = new Object();
        int v = UnsafeAccess.UNSAFE.arrayIndexScale(Object[].class);
        if(4 == v) {
            SpscUnboundedArrayQueue.REF_ELEMENT_SHIFT = 2;
            goto label_8;
        }
        if(8 == v) {
            SpscUnboundedArrayQueue.REF_ELEMENT_SHIFT = 3;
        label_8:
            SpscUnboundedArrayQueue.REF_ARRAY_BASE = (long)UnsafeAccess.UNSAFE.arrayBaseOffset(Object[].class);
            try {
                Field field0 = SpscUnboundedArrayQueueProducerFields.class.getDeclaredField("producerIndex");
                SpscUnboundedArrayQueue.P_INDEX_OFFSET = UnsafeAccess.UNSAFE.objectFieldOffset(field0);
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                throw new RuntimeException(noSuchFieldException0);
            }
            try {
                Field field1 = SpscUnboundedArrayQueueConsumerField.class.getDeclaredField("consumerIndex");
                SpscUnboundedArrayQueue.C_INDEX_OFFSET = UnsafeAccess.UNSAFE.objectFieldOffset(field1);
                return;
            }
            catch(NoSuchFieldException noSuchFieldException1) {
                throw new RuntimeException(noSuchFieldException1);
            }
        }
        throw new IllegalStateException("Unknown pointer size");
    }

    public SpscUnboundedArrayQueue(int v) {
        int v1 = Pow2.roundToPowerOfTwo(v);
        long v2 = (long)(v1 - 1);
        Object[] arr_object = new Object[v1 + 1];
        this.producerBuffer = arr_object;
        this.producerMask = v2;
        this.adjustLookAheadStep(v1);
        this.consumerBuffer = arr_object;
        this.consumerMask = v2;
        this.producerLookAhead = v2 - 1L;
        this.soProducerIndex(0L);
    }

    private void adjustLookAheadStep(int v) {
    }

    private static long calcDirectOffset(long v) {
        return SpscUnboundedArrayQueue.REF_ARRAY_BASE + (v << SpscUnboundedArrayQueue.REF_ELEMENT_SHIFT);
    }

    private static long calcWrappedOffset(long v, long v1) {
        return SpscUnboundedArrayQueue.calcDirectOffset(v & v1);
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.QueueProgressIndicators
    public long currentConsumerIndex() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.QueueProgressIndicators
    public long currentProducerIndex() {
    }

    @Override
    public final Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    private long lvConsumerIndex() {
    }

    private static Object lvElement(Object[] arr_object, long v) {
    }

    private Object[] lvNext(Object[] arr_object) {
    }

    private long lvProducerIndex() {
    }

    private Object newBufferPeek(Object[] arr_object, long v, long v1) {
        this.consumerBuffer = arr_object;
        return SpscUnboundedArrayQueue.lvElement(arr_object, SpscUnboundedArrayQueue.calcWrappedOffset(v, v1));
    }

    private Object newBufferPoll(Object[] arr_object, long v, long v1) {
    }

    @Override
    public final boolean offer(Object object0) {
    }

    @Override
    public final Object peek() {
        Object[] arr_object = this.consumerBuffer;
        long v = this.consumerIndex;
        long v1 = this.consumerMask;
        Object object0 = SpscUnboundedArrayQueue.lvElement(arr_object, SpscUnboundedArrayQueue.calcWrappedOffset(v, v1));
        return object0 == SpscUnboundedArrayQueue.HAS_NEXT ? this.newBufferPeek(this.lvNext(arr_object), v, v1) : object0;
    }

    @Override
    public final Object poll() {
        Object[] arr_object = this.consumerBuffer;
        long v = this.consumerIndex;
        long v1 = this.consumerMask;
        long v2 = SpscUnboundedArrayQueue.calcWrappedOffset(v, v1);
        Object object0 = SpscUnboundedArrayQueue.lvElement(arr_object, v2);
        int v3 = object0 == SpscUnboundedArrayQueue.HAS_NEXT ? 1 : 0;
        if(object0 != null && v3 == 0) {
            this.soConsumerIndex(v + 1L);
            SpscUnboundedArrayQueue.soElement(arr_object, v2, null);
            return object0;
        }
        return v3 == 0 ? null : this.newBufferPoll(this.lvNext(arr_object), v, v1);
    }

    private void resize(Object[] arr_object, long v, long v1, Object object0, long v2) {
    }

    @Override
    public final int size() {
        long v2;
        long v1;
        for(long v = this.lvConsumerIndex(); true; v = v2) {
            v1 = this.lvProducerIndex();
            v2 = this.lvConsumerIndex();
            if(v == v2) {
                break;
            }
        }
        return (int)(v1 - v2);
    }

    private void soConsumerIndex(long v) {
    }

    private static void soElement(Object[] arr_object, long v, Object object0) {
    }

    private void soNext(Object[] arr_object, Object[] arr_object1) {
    }

    private void soProducerIndex(long v) {
    }

    private boolean writeToQueue(Object[] arr_object, Object object0, long v, long v1) {
    }
}

