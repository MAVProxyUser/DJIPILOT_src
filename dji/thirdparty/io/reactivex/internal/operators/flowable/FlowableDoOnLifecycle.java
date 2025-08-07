package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.LongConsumer;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableDoOnLifecycle extends AbstractFlowableWithUpstream {
    static final class SubscriptionLambdaSubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        final Action onCancel;
        final LongConsumer onRequest;
        final Consumer onSubscribe;
        Subscription s;

        SubscriptionLambdaSubscriber(Subscriber subscriber0, Consumer consumer0, LongConsumer longConsumer0, Action action0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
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

    private final Action onCancel;
    private final LongConsumer onRequest;
    private final Consumer onSubscribe;

    public FlowableDoOnLifecycle(Flowable flowable0, Consumer consumer0, LongConsumer longConsumer0, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

