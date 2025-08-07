package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferBoundary extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class BufferOpenSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
            final BufferBoundarySubscriber parent;
            private static final long serialVersionUID;

            BufferOpenSubscriber(BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return this.get() == SubscriptionHelper.CANCELLED;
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
                SubscriptionHelper.setOnce(this, subscription0, 0x7FFFFFFFFFFFFFFFL);
            }
        }

        final Function bufferClose;
        final Publisher bufferOpen;
        final Callable bufferSupplier;
        Map buffers;
        volatile boolean cancelled;
        volatile boolean done;
        final Subscriber downstream;
        long emitted;
        final AtomicThrowable errors;
        long index;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CompositeDisposable subscribers;
        final AtomicReference upstream;

        BufferBoundarySubscriber(Subscriber subscriber0, Publisher publisher0, Function function0, Callable callable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0, Throwable throwable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferOpenSubscriber flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber0, long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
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

        void open(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class BufferCloseSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
        final long index;
        final BufferBoundarySubscriber parent;
        private static final long serialVersionUID;

        BufferCloseSubscriber(BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0, long v) {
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
            Subscription subscription0 = (Subscription)this.get();
            if(subscription0 != SubscriptionHelper.CANCELLED) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                subscription0.cancel();
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.index);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Function bufferClose;
    final Publisher bufferOpen;
    final Callable bufferSupplier;

    public FlowableBufferBoundary(Flowable flowable0, Publisher publisher0, Function function0, Callable callable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

