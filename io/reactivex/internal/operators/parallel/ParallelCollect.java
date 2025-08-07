package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelCollect extends ParallelFlowable {
    static final class ParallelCollectSubscriber extends DeferredScalarSubscriber {
        Object collection;
        final BiConsumer collector;
        boolean done;
        private static final long serialVersionUID;

        ParallelCollectSubscriber(Subscriber subscriber0, Object object0, BiConsumer biConsumer0) {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void cancel() {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final BiConsumer collector;
    final ParallelFlowable nmN;
    final Callable nmO;

    public ParallelCollect(ParallelFlowable parallelFlowable0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber, Throwable throwable0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

