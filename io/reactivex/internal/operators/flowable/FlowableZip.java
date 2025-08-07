package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableZip extends Flowable {
    static final class ZipCoordinator extends AtomicInteger implements Subscription {
        volatile boolean cancelled;
        final Object[] current;
        final boolean delayErrors;
        final Subscriber downstream;
        final AtomicThrowable errors;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final ZipSubscriber[] subscribers;
        final Function zipper;

        ZipCoordinator(Subscriber subscriber0, Function function0, int v, int v1, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZipSubscriber flowableZip$ZipSubscriber0, Throwable throwable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher[] arr_publisher, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
            }
        }

        void cancelAll() {
        }

        void drain() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class ZipSubscriber extends AtomicReference implements FlowableSubscriber, Subscription {
        volatile boolean done;
        final int limit;
        final ZipCoordinator parent;
        final int prefetch;
        long produced;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;

        ZipSubscriber(ZipCoordinator flowableZip$ZipCoordinator0, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this);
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

    final int bufferSize;
    final boolean delayError;
    final Publisher[] sources;
    final Iterable sourcesIterable;
    final Function zipper;

    public FlowableZip(Publisher[] arr_publisher, Iterable iterable0, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

