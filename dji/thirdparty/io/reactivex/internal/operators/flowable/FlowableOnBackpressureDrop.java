package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableOnBackpressureDrop extends AbstractFlowableWithUpstream implements Consumer {
    static final class BackpressureDropSubscriber extends AtomicLong implements Subscriber, Subscription {
        final Subscriber actual;
        boolean done;
        final Consumer onDrop;
        Subscription s;
        private static final long serialVersionUID;

        BackpressureDropSubscriber(Subscriber subscriber0, Consumer consumer0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer onDrop;

    public FlowableOnBackpressureDrop(Publisher publisher0) {
    }

    public FlowableOnBackpressureDrop(Publisher publisher0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Consumer
    public void accept(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

