package dji.thirdparty.rx.internal.util.unsafe;

import dji.thirdparty.rx.internal.util.atomic.LinkedQueueNode;

public final class SpscLinkedQueue extends BaseLinkedQueue {
    public SpscLinkedQueue() {
        this.spProducerNode(new LinkedQueueNode());
        this.spConsumerNode(this.producerNode);
        this.consumerNode.soNext(null);
    }

    @Override
    public boolean offer(Object object0) {
    }

    @Override
    public Object peek() {
    }

    @Override
    public Object poll() {
    }
}

