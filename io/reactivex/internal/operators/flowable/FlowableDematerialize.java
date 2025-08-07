package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDematerialize extends AbstractFlowableWithUpstream {
    static final class DematerializeSubscriber implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final Function njA;
        Subscription upstream;

        DematerializeSubscriber(Subscriber subscriber0, Function function0) {
            this.downstream = subscriber0;
            this.njA = function0;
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
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function njA;

    public FlowableDematerialize(Flowable flowable0, Function function0) {
        super(flowable0);
        this.njA = function0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

