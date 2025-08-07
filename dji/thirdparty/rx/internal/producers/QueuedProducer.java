package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.MissingBackpressureException;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class QueuedProducer extends AtomicLong implements Observer, Producer {
    static final Object NULL_SENTINEL;
    final Subscriber child;
    volatile boolean done;
    Throwable error;
    final Queue queue;
    private static final long serialVersionUID;
    final AtomicInteger wip;

    static {
    }

    public QueuedProducer(Subscriber subscriber0) {
    }

    public QueuedProducer(Subscriber subscriber0, Queue queue0) {
        this.child = subscriber0;
        this.queue = queue0;
        this.wip = new AtomicInteger();
    }

    private boolean checkTerminated(boolean z, boolean z1) {
    }

    private void drain() {
    }

    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
        if(!this.offer(object0)) {
            this.onError(new MissingBackpressureException());
        }
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
    }
}

