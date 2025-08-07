package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class SingleFlatMapPublisher extends Flowable {
    static final class SingleFlatMapPublisherObserver extends AtomicLong implements FlowableSubscriber, SingleObserver, Subscription {
        Disposable disposable;
        final Subscriber downstream;
        final Function mapper;
        final AtomicReference parent;
        private static final long serialVersionUID;

        SingleFlatMapPublisherObserver(Subscriber subscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.SingleObserver, org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            SubscriptionHelper.deferredSetOnce(this.parent, this, subscription0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            SubscriptionHelper.deferredRequest(this.parent, this, v);
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapPublisher(SingleSource singleSource0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

