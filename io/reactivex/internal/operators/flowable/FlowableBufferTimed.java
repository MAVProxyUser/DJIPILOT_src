package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferTimed extends AbstractFlowableWithUpstream {
    static final class BufferExactBoundedSubscriber extends QueueDrainSubscriber implements Disposable, Runnable, Subscription {
        Collection buffer;
        final Callable bufferSupplier;
        long consumerIndex;
        final int maxSize;
        final Worker nhP;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        Disposable timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;

        BufferExactBoundedSubscriber(Subscriber subscriber0, Callable callable0, long v, TimeUnit timeUnit0, int v1, boolean z, Worker scheduler$Worker0) {
        }

        @Override  // io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Collection collection0) {
            subscriber0.onNext(collection0);
            return true;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            synchronized(this) {
                this.buffer = null;
            }
            this.upstream.cancel();
            this.nhP.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            synchronized(this) {
                this.buffer = null;
            }
            this.downstream.onError(throwable0);
            this.nhP.dispose();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            Collection collection0;
            if(!SubscriptionHelper.validate(this.upstream, subscription0)) {
                return;
            }
            this.upstream = subscription0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.nhP.dispose();
                subscription0.cancel();
                EmptySubscription.error(throwable0, this.downstream);
                return;
            }
            this.buffer = collection0;
            this.downstream.onSubscribe(this);
            this.timer = this.nhP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.timespan, this.timespan, this.unit);
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            this.requested(v);
        }

        @Override
        public void run() {
        }
    }

    static final class BufferExactUnboundedSubscriber extends QueueDrainSubscriber implements Disposable, Runnable, Subscription {
        Collection buffer;
        final Callable bufferSupplier;
        final Scheduler scheduler;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;

        BufferExactUnboundedSubscriber(Subscriber subscriber0, Callable callable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        @Override
        public void run() {
        }
    }

    static final class BufferSkipBoundedSubscriber extends QueueDrainSubscriber implements Runnable, Subscription {
        final class RemoveFromBuffer implements Runnable {
            private final Collection buffer;
            final BufferSkipBoundedSubscriber njm;

            RemoveFromBuffer(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Collection collection0) {
            }

            @Override
            public void run() {
            }
        }

        final Callable bufferSupplier;
        final List buffers;
        final Worker nhP;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;

        BufferSkipBoundedSubscriber(Subscriber subscriber0, Callable callable0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Object object0, boolean z, Disposable disposable0) {
        }

        @Override  // io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear() {
            synchronized(this) {
                this.buffers.clear();
                return;
            }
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
            Collection collection0;
            if(!SubscriptionHelper.validate(this.upstream, subscription0)) {
                return;
            }
            this.upstream = subscription0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.nhP.dispose();
                subscription0.cancel();
                EmptySubscription.error(throwable0, this.downstream);
                return;
            }
            this.buffers.add(collection0);
            this.downstream.onSubscribe(this);
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
            this.nhP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.timeskip, this.timeskip, this.unit);
            RemoveFromBuffer flowableBufferTimed$BufferSkipBoundedSubscriber$RemoveFromBuffer0 = new RemoveFromBuffer(this, collection0);
            this.nhP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableBufferTimed$BufferSkipBoundedSubscriber$RemoveFromBuffer0, this.timespan, this.unit);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            this.requested(v);
        }

        @Override
        public void run() {
        }
    }

    final Callable bufferSupplier;
    final int maxSize;
    final boolean restartTimerOnMaxSize;
    final Scheduler scheduler;
    final long timeskip;
    final long timespan;
    final TimeUnit unit;

    public FlowableBufferTimed(Flowable flowable0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0, int v2, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

