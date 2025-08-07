package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBuffer extends AbstractFlowableWithUpstream {
    static final class PublisherBufferExactSubscriber implements FlowableSubscriber, Subscription {
        Collection buffer;
        final Callable bufferSupplier;
        boolean done;
        final Subscriber downstream;
        int index;
        final int size;
        Subscription upstream;

        PublisherBufferExactSubscriber(Subscriber subscriber0, int v, Callable callable0) {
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
            Collection collection0 = this.buffer;
            if(collection0 != null && !collection0.isEmpty()) {
                this.downstream.onNext(collection0);
            }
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
    }

    static final class PublisherBufferOverlappingSubscriber extends AtomicLong implements FlowableSubscriber, BooleanSupplier, Subscription {
        final Callable bufferSupplier;
        final ArrayDeque buffers;
        volatile boolean cancelled;
        boolean done;
        final Subscriber downstream;
        int index;
        final AtomicBoolean once;
        long produced;
        private static final long serialVersionUID;
        final int size;
        final int skip;
        Subscription upstream;

        PublisherBufferOverlappingSubscriber(Subscriber subscriber0, int v, int v1, Callable callable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.functions.BooleanSupplier
        public boolean getAsBoolean() {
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
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class PublisherBufferSkipSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        Collection buffer;
        final Callable bufferSupplier;
        boolean done;
        final Subscriber downstream;
        int index;
        private static final long serialVersionUID;
        final int size;
        final int skip;
        Subscription upstream;

        PublisherBufferSkipSubscriber(Subscriber subscriber0, int v, int v1, Callable callable0) {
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
            if(this.done) {
                return;
            }
            Collection collection0 = this.buffer;
            int v = this.index + 1;
            if(this.index == 0) {
                try {
                    collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.cancel();
                    this.onError(throwable0);
                    return;
                }
                this.buffer = collection0;
            }
            if(collection0 != null) {
                collection0.add(object0);
                if(collection0.size() == this.size) {
                    this.buffer = null;
                    this.downstream.onNext(collection0);
                }
            }
            if(v == this.skip) {
                v = 0;
            }
            this.index = v;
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
    }

    final Callable bufferSupplier;
    final int size;
    final int skip;

    public FlowableBuffer(Flowable flowable0, int v, int v1, Callable callable0) {
        super(flowable0);
        this.size = v;
        this.skip = v1;
        this.bufferSupplier = callable0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

