package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableBuffer extends AbstractFlowableWithUpstream {
    static final class PublisherBufferExactSubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        Collection buffer;
        final Callable bufferSupplier;
        boolean done;
        int index;
        Subscription s;
        final int size;

        PublisherBufferExactSubscriber(Subscriber subscriber0, int v, Callable callable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class PublisherBufferOverlappingSubscriber extends AtomicLong implements BooleanSupplier, Subscriber, Subscription {
        final Subscriber actual;
        final Callable bufferSupplier;
        final ArrayDeque buffers;
        volatile boolean cancelled;
        boolean done;
        int index;
        final AtomicBoolean once;
        long produced;
        Subscription s;
        private static final long serialVersionUID;
        final int size;
        final int skip;

        PublisherBufferOverlappingSubscriber(Subscriber subscriber0, int v, int v1, Callable callable0) {
            this.actual = subscriber0;
            this.size = v;
            this.skip = v1;
            this.bufferSupplier = callable0;
            this.once = new AtomicBoolean();
            this.buffers = new ArrayDeque();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BooleanSupplier
        public boolean getAsBoolean() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class PublisherBufferSkipSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        Collection buffer;
        final Callable bufferSupplier;
        boolean done;
        int index;
        Subscription s;
        private static final long serialVersionUID;
        final int size;
        final int skip;

        PublisherBufferSkipSubscriber(Subscriber subscriber0, int v, int v1, Callable callable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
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
                    this.actual.onNext(collection0);
                }
            }
            if(v == this.skip) {
                v = 0;
            }
            this.index = v;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Callable bufferSupplier;
    final int size;
    final int skip;

    public FlowableBuffer(Publisher publisher0, int v, int v1, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

