package dji.thirdparty.rx.internal.util.atomic;

import java.util.concurrent.atomic.AtomicReference;

public final class LinkedQueueNode extends AtomicReference {
    private static final long serialVersionUID;
    private Object value;

    public LinkedQueueNode() {
    }

    public LinkedQueueNode(Object object0) {
    }

    public Object getAndNullValue() {
    }

    public Object lpValue() {
    }

    public LinkedQueueNode lvNext() {
    }

    public void soNext(LinkedQueueNode linkedQueueNode0) {
        this.lazySet(linkedQueueNode0);
    }

    public void spValue(Object object0) {
    }
}

