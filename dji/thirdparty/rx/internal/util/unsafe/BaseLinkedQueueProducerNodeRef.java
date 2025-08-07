package dji.thirdparty.rx.internal.util.unsafe;

import dji.thirdparty.rx.internal.util.atomic.LinkedQueueNode;

abstract class BaseLinkedQueueProducerNodeRef extends BaseLinkedQueuePad0 {
    protected static final long P_NODE_OFFSET;
    protected LinkedQueueNode producerNode;

    static {
    }

    protected final LinkedQueueNode lpProducerNode() {
    }

    protected final LinkedQueueNode lvProducerNode() {
        return (LinkedQueueNode)UnsafeAccess.UNSAFE.getObjectVolatile(this, BaseLinkedQueueProducerNodeRef.P_NODE_OFFSET);
    }

    protected final void spProducerNode(LinkedQueueNode linkedQueueNode0) {
    }
}

