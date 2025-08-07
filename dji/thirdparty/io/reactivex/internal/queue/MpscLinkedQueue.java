package dji.thirdparty.io.reactivex.internal.queue;

import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicReference;

public final class MpscLinkedQueue implements SimplePlainQueue {
    static final class LinkedQueueNode extends AtomicReference {
        private static final long serialVersionUID;
        private Object value;

        LinkedQueueNode() {
        }

        LinkedQueueNode(Object object0) {
            this.spValue(object0);
        }

        public Object getAndNullValue() {
        }

        public Object lpValue() {
        }

        public LinkedQueueNode lvNext() {
        }

        public void soNext(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
        }

        public void spValue(Object object0) {
        }
    }

    private final AtomicReference consumerNode;
    private final AtomicReference producerNode;

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    LinkedQueueNode lpConsumerNode() {
    }

    LinkedQueueNode lvConsumerNode() {
    }

    LinkedQueueNode lvProducerNode() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue
    public Object poll() {
    }

    void spConsumerNode(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
    }

    LinkedQueueNode xchgProducerNode(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
    }
}

