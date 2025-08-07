package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicInteger;

public final class SingleDelayedProducer extends AtomicInteger implements Producer {
    static final int HAS_REQUEST_HAS_VALUE;
    static final int HAS_REQUEST_NO_VALUE;
    static final int NO_REQUEST_HAS_VALUE;
    static final int NO_REQUEST_NO_VALUE;
    final Subscriber child;
    private static final long serialVersionUID;
    Object value;

    public SingleDelayedProducer(Subscriber subscriber0) {
    }

    private static void emit(Subscriber subscriber0, Object object0) {
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
    }

    public void setValue(Object object0) {
    }
}

