package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFromObservable extends Flowable {
    static final class SubscriberObserver implements Observer, Subscription {
        final Subscriber downstream;
        Disposable upstream;

        SubscriberObserver(Subscriber subscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    private final Observable upstream;

    public FlowableFromObservable(Observable observable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        SubscriberObserver flowableFromObservable$SubscriberObserver0 = new SubscriberObserver(subscriber0);
        this.upstream.subscribe(flowableFromObservable$SubscriberObserver0);
    }
}

