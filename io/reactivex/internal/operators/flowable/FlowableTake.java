package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTake extends AbstractFlowableWithUpstream {
    static final class TakeSubscriber extends AtomicBoolean implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final long limit;
        long remaining;
        private static final long serialVersionUID;
        Subscription upstream;

        TakeSubscriber(Subscriber subscriber0, long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(!this.done) {
                long v = this.remaining;
                this.remaining = v - 1L;
                if(v > 0L) {
                    int v1 = this.remaining == 0L ? 1 : 0;
                    this.downstream.onNext(object0);
                    if(v1 != 0) {
                        this.upstream.cancel();
                        this.onComplete();
                    }
                }
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final long limit;

    public FlowableTake(Flowable flowable0, long v) {
        super(flowable0);
        this.limit = v;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

