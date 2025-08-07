package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.internal.operators.BackpressureUtils;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class QueuedValueProducer extends AtomicLong implements Producer {
    static final Object NULL_SENTINEL;
    final Subscriber child;
    final Queue queue;
    private static final long serialVersionUID;
    final AtomicInteger wip;

    static {
    }

    public QueuedValueProducer(Subscriber subscriber0) {
    }

    public QueuedValueProducer(Subscriber subscriber0, Queue queue0) {
    }

    private void drain() {
    }

    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(v1 > 0) {
                BackpressureUtils.getAndAddRequest(this, v);
                this.drain();
            }
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }
}

