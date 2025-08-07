package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SingleProducer extends AtomicBoolean implements Producer {
    final Subscriber child;
    private static final long serialVersionUID;
    final Object value;

    public SingleProducer(Subscriber subscriber0, Object object0) {
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(v1 == 0) {
                return;
            }
            if(this.compareAndSet(false, true)) {
                Subscriber subscriber0 = this.child;
                Object object0 = this.value;
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                try {
                    subscriber0.onNext(object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, subscriber0, object0);
                    return;
                }
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                subscriber0.onCompleted();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }
}

