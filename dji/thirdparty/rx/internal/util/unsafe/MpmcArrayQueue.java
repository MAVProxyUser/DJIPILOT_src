package dji.thirdparty.rx.internal.util.unsafe;

public class MpmcArrayQueue extends MpmcArrayQueueConsumerField {
    long p30;
    long p31;
    long p32;
    long p33;
    long p34;
    long p35;
    long p36;
    long p37;
    long p40;
    long p41;
    long p42;
    long p43;
    long p44;
    long p45;
    long p46;

    public MpmcArrayQueue(int v) {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object peek() {
        Object object0;
        do {
            long v = this.lvConsumerIndex();
            object0 = this.lpElement(this.calcElementOffset(v));
        }
        while(object0 == null && v != this.lvProducerIndex());
        return object0;
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object poll() {
        long[] arr_v = this.sequenceBuffer;
        long v = -1L;
        do {
        label_2:
            long v1 = this.lvConsumerIndex();
            long v2 = this.calcSequenceOffset(v1);
            long v3 = v1 + 1L;
            int v4 = Long.compare(this.lvSequence(arr_v, v2) - v3, 0L);
            if(v4 == 0) {
                if(!this.casConsumerIndex(v1, v3)) {
                    goto label_2;
                }
                long v5 = this.calcElementOffset(v1);
                Object object0 = this.lpElement(v5);
                this.spElement(v5, null);
                this.soSequence(arr_v, v2, v1 + this.mask + 1L);
                return object0;
            }
            if(v4 >= 0 || v1 < v) {
                goto label_2;
            }
            v = this.lvProducerIndex();
        }
        while(v1 != v);
        return null;
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public int size() {
    }
}

