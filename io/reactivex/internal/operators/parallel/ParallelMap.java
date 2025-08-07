package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelMap extends ParallelFlowable {
    static final class ParallelMapConditionalSubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final ConditionalSubscriber downstream;
        final Function mapper;
        Subscription upstream;

        ParallelMapConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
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
            this.upstream.request(v);
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class ParallelMapSubscriber implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final Function mapper;
        Subscription upstream;

        ParallelMapSubscriber(Subscriber subscriber0, Function function0) {
            this.downstream = subscriber0;
            this.mapper = function0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.downstream.onError(throwable0);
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

    final Function mapper;
    final ParallelFlowable nmN;

    public ParallelMap(ParallelFlowable parallelFlowable0, Function function0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

