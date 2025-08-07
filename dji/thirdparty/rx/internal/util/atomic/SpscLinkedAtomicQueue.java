package dji.thirdparty.rx.internal.util.atomic;

public final class SpscLinkedAtomicQueue extends BaseLinkedAtomicQueue {
    @Override
    public boolean offer(Object object0) {
    }

    @Override
    public Object peek() {
        LinkedQueueNode linkedQueueNode0 = this.lpConsumerNode().lvNext();
        return linkedQueueNode0 == null ? null : linkedQueueNode0.lpValue();
    }

    @Override
    public Object poll() {
    }
}

