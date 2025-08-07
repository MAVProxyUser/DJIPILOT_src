package dji.thirdparty.rx.internal.util.unsafe;

public final class SpmcArrayQueue extends SpmcArrayQueueL3Pad {
    public SpmcArrayQueue(int v) {
        super(v);
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public boolean offer(Object object0) {
        if(object0 != null) {
            Object[] arr_object = this.buffer;
            long v = this.mask;
            long v1 = this.lvProducerIndex();
            long v2 = this.calcElementOffset(v1);
            if(this.lvElement(arr_object, v2) != null) {
                if(v1 - this.lvConsumerIndex() > v) {
                    return false;
                }
                while(this.lvElement(arr_object, v2) != null) {
                }
            }
            this.spElement(arr_object, v2, object0);
            this.soTail(v1 + 1L);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object peek() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public Object poll() {
    }

    @Override  // dji.thirdparty.rx.internal.util.unsafe.MessagePassingQueue
    public int size() {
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
}

