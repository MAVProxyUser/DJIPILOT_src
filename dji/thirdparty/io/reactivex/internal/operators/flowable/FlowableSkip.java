package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableSkip extends AbstractFlowableWithUpstream {
    static final class SkipSubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        long remaining;
        Subscription s;

        SkipSubscriber(Subscriber subscriber0, long v) {
            this.actual = subscriber0;
            this.remaining = v;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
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

    final long n;

    public FlowableSkip(Publisher publisher0, long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        this.source.subscribe(new SkipSubscriber(subscriber0, this.n));
    }
}

