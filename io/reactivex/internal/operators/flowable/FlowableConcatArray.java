package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatArray extends Flowable {
    static final class ConcatArraySubscriber extends SubscriptionArbiter implements FlowableSubscriber {
        final boolean delayError;
        final Subscriber downstream;
        List errors;
        int index;
        long produced;
        private static final long serialVersionUID;
        final Publisher[] sources;
        final AtomicInteger wip;

        ConcatArraySubscriber(Publisher[] arr_publisher, boolean z, Subscriber subscriber0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.delayError) {
                List list0 = this.errors;
                if(list0 == null) {
                    list0 = new ArrayList(this.sources.length - this.index + 1);
                    this.errors = list0;
                }
                list0.add(throwable0);
                this.onComplete();
                return;
            }
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final boolean delayError;
    final Publisher[] sources;

    public FlowableConcatArray(Publisher[] arr_publisher, boolean z) {
        this.sources = arr_publisher;
        this.delayError = z;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

