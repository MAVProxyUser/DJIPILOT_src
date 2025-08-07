package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDelaySubscriptionOther extends Flowable {
    static final class MainSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        final class OtherSubscriber extends AtomicReference implements FlowableSubscriber {
            private static final long serialVersionUID;

            OtherSubscriber(MainSubscriber flowableDelaySubscriptionOther$MainSubscriber0) {
            }

            @Override  // org.reactivestreams.Subscriber
            public void onComplete() {
            }

            @Override  // org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.FlowableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

        final Subscriber downstream;
        final Publisher main;
        final OtherSubscriber other;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        MainSubscriber(Subscriber subscriber0, Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void next() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher main;
    final Publisher other;

    public FlowableDelaySubscriptionOther(Publisher publisher0, Publisher publisher1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        MainSubscriber flowableDelaySubscriptionOther$MainSubscriber0 = new MainSubscriber(subscriber0, this.main);
        subscriber0.onSubscribe(flowableDelaySubscriptionOther$MainSubscriber0);
        this.other.subscribe(flowableDelaySubscriptionOther$MainSubscriber0.other);
    }
}

