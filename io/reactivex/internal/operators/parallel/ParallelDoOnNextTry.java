package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelDoOnNextTry extends ParallelFlowable {
    static final class ParallelDoOnNextConditionalSubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final ConditionalSubscriber downstream;
        final BiFunction nmP;
        final Consumer onNext;
        Subscription upstream;

        ParallelDoOnNextConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Consumer consumer0, BiFunction biFunction0) {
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

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class ParallelDoOnNextSubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final BiFunction nmP;
        final Consumer onNext;
        Subscription upstream;

        ParallelDoOnNextSubscriber(Subscriber subscriber0, Consumer consumer0, BiFunction biFunction0) {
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
            if(!this.tryOnNext(object0)) {
                this.upstream.request(1L);
            }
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
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    final ParallelFlowable nmN;
    final BiFunction nmP;
    final Consumer onNext;

    public ParallelDoOnNextTry(ParallelFlowable parallelFlowable0, Consumer consumer0, BiFunction biFunction0) {
        this.nmN = parallelFlowable0;
        this.onNext = consumer0;
        this.nmP = biFunction0;
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_subscriber)) {
            return;
        }
        Subscriber[] arr_subscriber1 = new Subscriber[arr_subscriber.length];
        for(int v = 0; v < arr_subscriber.length; ++v) {
            Subscriber subscriber0 = arr_subscriber[v];
            arr_subscriber1[v] = (subscriber0 instanceof ConditionalSubscriber) ? new ParallelDoOnNextConditionalSubscriber(((ConditionalSubscriber)subscriber0), this.onNext, this.nmP) : new ParallelDoOnNextSubscriber(subscriber0, this.onNext, this.nmP);
        }
        this.nmN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_subscriber1);
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
        return this.nmN.ejl();
    }

    class io.reactivex.internal.operators.parallel.ParallelDoOnNextTry.1 {
        static final int[] nmQ;

        static {
        }
    }

}

