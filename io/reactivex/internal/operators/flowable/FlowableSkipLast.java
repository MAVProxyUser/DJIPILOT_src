package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSkipLast extends AbstractFlowableWithUpstream {
    static final class SkipLastSubscriber extends ArrayDeque implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        private static final long serialVersionUID;
        final int skip;
        Subscription upstream;

        SkipLastSubscriber(Subscriber subscriber0, int v) {
            super(v);
            this.downstream = subscriber0;
            this.skip = v;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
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
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            this.upstream.request(v);
        }
    }

    final int skip;

    public FlowableSkipLast(Flowable flowable0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

