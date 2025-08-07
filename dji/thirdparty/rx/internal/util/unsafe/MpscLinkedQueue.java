package dji.thirdparty.rx.internal.util.unsafe;

import dji.thirdparty.rx.internal.util.atomic.LinkedQueueNode;

public final class MpscLinkedQueue extends BaseLinkedQueue {
    @Override
    public final boolean offer(Object object0) {
    }

    @Override
    public final Object peek() {
    }

    @Override
    public final Object poll() {
        LinkedQueueNode linkedQueueNode2;
        LinkedQueueNode linkedQueueNode0 = this.lpConsumerNode();
        LinkedQueueNode linkedQueueNode1 = linkedQueueNode0.lvNext();
        if(linkedQueueNode1 != null) {
            Object object0 = linkedQueueNode1.getAndNullValue();
            this.spConsumerNode(linkedQueueNode1);
            return object0;
        }
        if(linkedQueueNode0 != this.lvProducerNode()) {
            do {
                linkedQueueNode2 = linkedQueueNode0.lvNext();
            }
            while(linkedQueueNode2 == null);
            Object object1 = linkedQueueNode2.getAndNullValue();
            this.consumerNode = linkedQueueNode2;
            return object1;
        }
        return null;
    }

    protected final LinkedQueueNode xchgProducerNode(LinkedQueueNode linkedQueueNode0) {
    }
}

