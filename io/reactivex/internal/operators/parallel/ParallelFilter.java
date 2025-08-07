package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelFilter extends ParallelFlowable {
    static abstract class BaseFilterSubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final Predicate predicate;
        Subscription upstream;

        BaseFilterSubscriber(Predicate predicate0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }
    }

    static final class ParallelFilterConditionalSubscriber extends BaseFilterSubscriber {
        final ConditionalSubscriber downstream;

        ParallelFilterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Predicate predicate0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class ParallelFilterSubscriber extends BaseFilterSubscriber {
        final Subscriber downstream;

        ParallelFilterSubscriber(Subscriber subscriber0, Predicate predicate0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    final ParallelFlowable nmN;
    final Predicate predicate;

    public ParallelFilter(ParallelFlowable parallelFlowable0, Predicate predicate0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

