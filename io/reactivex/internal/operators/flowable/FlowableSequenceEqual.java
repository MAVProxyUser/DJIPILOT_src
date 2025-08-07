package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSequenceEqual extends Flowable {
    static final class EqualCoordinator extends DeferredScalarSubscription implements EqualCoordinatorHelper {
        final BiPredicate comparer;
        final AtomicThrowable error;
        final EqualSubscriber first;
        final EqualSubscriber second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;
        final AtomicInteger wip;

        EqualCoordinator(Subscriber subscriber0, int v, BiPredicate biPredicate0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, Publisher publisher1) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        void cancelAndClear() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void innerError(Throwable throwable0) {
        }
    }

    interface EqualCoordinatorHelper {
        void drain();

        void innerError(Throwable arg1);
    }

    static final class EqualSubscriber extends AtomicReference implements FlowableSubscriber {
        volatile boolean done;
        final int limit;
        final EqualCoordinatorHelper parent;
        final int prefetch;
        long produced;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;

        EqualSubscriber(EqualCoordinatorHelper flowableSequenceEqual$EqualCoordinatorHelper0, int v) {
        }

        public void cancel() {
        }

        void clear() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            this.parent.drain();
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

        public void request() {
        }
    }

    final BiPredicate comparer;
    final Publisher nkl;
    final Publisher nkm;
    final int prefetch;

    public FlowableSequenceEqual(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

