package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelMapTry extends ParallelFlowable {
    static final class ParallelMapTryConditionalSubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final ConditionalSubscriber downstream;
        final Function mapper;
        final BiFunction nmP;
        Subscription upstream;

        ParallelMapTryConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0, BiFunction biFunction0) {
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

    static final class ParallelMapTrySubscriber implements ConditionalSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final Function mapper;
        final BiFunction nmP;
        Subscription upstream;

        ParallelMapTrySubscriber(Subscriber subscriber0, Function function0, BiFunction biFunction0) {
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
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    final Function mapper;
    final ParallelFlowable nmN;
    final BiFunction nmP;

    public ParallelMapTry(ParallelFlowable parallelFlowable0, Function function0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }

    class io.reactivex.internal.operators.parallel.ParallelMapTry.1 {
        static final int[] nmQ;

        static {
        }
    }

}

