package dji.thirdparty.rx.internal.util.unsafe;

import dji.thirdparty.rx.internal.util.atomic.LinkedQueueNode;

abstract class BaseLinkedQueueConsumerNodeRef extends BaseLinkedQueuePad1 {
    protected static final long C_NODE_OFFSET;
    protected LinkedQueueNode consumerNode;

    static {
    }

    protected final LinkedQueueNode lpConsumerNode() {
        return this.consumerNode;
    }

    protected final LinkedQueueNode lvConsumerNode() {
    }

    protected final void spConsumerNode(LinkedQueueNode linkedQueueNode0) {
    }
}

