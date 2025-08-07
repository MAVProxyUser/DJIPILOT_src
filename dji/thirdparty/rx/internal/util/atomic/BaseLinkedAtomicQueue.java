package dji.thirdparty.rx.internal.util.atomic;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

abstract class BaseLinkedAtomicQueue extends AbstractQueue {
    private final AtomicReference consumerNode;
    private final AtomicReference producerNode;

    public BaseLinkedAtomicQueue() {
        this.producerNode = new AtomicReference();
        this.consumerNode = new AtomicReference();
    }

    @Override
    public final boolean isEmpty() {
    }

    @Override
    public final Iterator iterator() {
    }

    protected final LinkedQueueNode lpConsumerNode() {
    }

    protected final LinkedQueueNode lpProducerNode() {
    }

    protected final LinkedQueueNode lvConsumerNode() {
    }

    protected final LinkedQueueNode lvProducerNode() {
    }

    @Override
    public final int size() {
        LinkedQueueNode linkedQueueNode2;
        LinkedQueueNode linkedQueueNode0 = this.lvConsumerNode();
        LinkedQueueNode linkedQueueNode1 = this.lvProducerNode();
        int v = 0;
        while(linkedQueueNode0 != linkedQueueNode1 && v < 0x7FFFFFFF) {
            do {
                linkedQueueNode2 = linkedQueueNode0.lvNext();
            }
            while(linkedQueueNode2 == null);
            ++v;
            linkedQueueNode0 = linkedQueueNode2;
        }
        return v;
    }

    protected final void spConsumerNode(LinkedQueueNode linkedQueueNode0) {
    }

    protected final void spProducerNode(LinkedQueueNode linkedQueueNode0) {
    }

    protected final LinkedQueueNode xchgProducerNode(LinkedQueueNode linkedQueueNode0) {
    }
}

