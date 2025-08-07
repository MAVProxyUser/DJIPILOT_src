package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicReference;

public final class MpscLinkedQueue implements SimplePlainQueue {
    static final class LinkedQueueNode extends AtomicReference {
        private static final long serialVersionUID;
        private Object value;

        LinkedQueueNode() {
        }

        LinkedQueueNode(Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
            this.lazySet(mpscLinkedQueue$LinkedQueueNode0);
        }

        public LinkedQueueNode ejx() {
            return (LinkedQueueNode)this.get();
        }

        public Object getAndNullValue() {
        }

        public Object lpValue() {
        }

        public void spValue(Object object0) {
            this.value = object0;
        }
    }

    private final AtomicReference consumerNode;
    private final AtomicReference producerNode;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
    }

    LinkedQueueNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    LinkedQueueNode eju() {
    }

    LinkedQueueNode ejv() {
    }

    LinkedQueueNode ejw() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // io.reactivex.internal.fuseable.SimplePlainQueue
    public Object poll() {
    }
}

