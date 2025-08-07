package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableAmb extends Flowable {
    static final class AmbCoordinator implements Subscription {
        final Subscriber downstream;
        final AmbInnerSubscriber[] njf;
        final AtomicInteger winner;

        AmbCoordinator(Subscriber subscriber0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher[] arr_publisher) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                int v1 = this.winner.get();
                if(v1 > 0) {
                    this.njf[v1 - 1].request(v);
                    return;
                }
                if(v1 == 0) {
                    AmbInnerSubscriber[] arr_flowableAmb$AmbInnerSubscriber = this.njf;
                    for(int v2 = 0; v2 < arr_flowableAmb$AmbInnerSubscriber.length; ++v2) {
                        arr_flowableAmb$AmbInnerSubscriber[v2].request(v);
                    }
                }
            }
        }

        public boolean win(int v) {
        }
    }

    static final class AmbInnerSubscriber extends AtomicReference implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        final int index;
        final AtomicLong missedRequested;
        final AmbCoordinator parent;
        private static final long serialVersionUID;
        boolean won;

        AmbInnerSubscriber(AmbCoordinator flowableAmb$AmbCoordinator0, int v, Subscriber subscriber0) {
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
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher[] sources;
    final Iterable sourcesIterable;

    public FlowableAmb(Publisher[] arr_publisher, Iterable iterable0) {
        this.sources = arr_publisher;
        this.sourcesIterable = iterable0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

