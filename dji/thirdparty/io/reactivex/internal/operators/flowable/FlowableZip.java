package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableZip extends Flowable {
    static final class ZipCoordinator extends AtomicInteger implements Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final Object[] current;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicThrowable errors;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final ZipSubscriber[] subscribers;
        final Function zipper;

        ZipCoordinator(Subscriber subscriber0, Function function0, int v, int v1, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
            }
        }

        void cancelAll() {
            ZipSubscriber[] arr_flowableZip$ZipSubscriber = this.subscribers;
            for(int v = 0; v < arr_flowableZip$ZipSubscriber.length; ++v) {
                arr_flowableZip$ZipSubscriber[v].cancel();
            }
        }

        void drain() {
        }

        void error(ZipSubscriber flowableZip$ZipSubscriber0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        void subscribe(Publisher[] arr_publisher, int v) {
            ZipSubscriber[] arr_flowableZip$ZipSubscriber = this.subscribers;
            for(int v1 = 0; v1 < v && !this.done && !this.cancelled && ((this.delayErrors) || this.errors.get() == null); ++v1) {
                arr_publisher[v1].subscribe(arr_flowableZip$ZipSubscriber[v1]);
            }
        }
    }

    static final class ZipSubscriber extends AtomicReference implements Subscriber, Subscription {
        volatile boolean done;
        final int index;
        final int limit;
        final ZipCoordinator parent;
        final int prefetch;
        long produced;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;

        ZipSubscriber(ZipCoordinator flowableZip$ZipCoordinator0, int v, int v1) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.parent.error(this, throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.setOnce(this, subscription0)) {
                if((subscription0 instanceof QueueSubscription)) {
                    int v = ((QueueSubscription)subscription0).requestFusion(3);
                    if(v == 1) {
                        this.sourceMode = 1;
                        this.queue = (QueueSubscription)subscription0;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if(v == 2) {
                        this.sourceMode = 2;
                        this.queue = (QueueSubscription)subscription0;
                        subscription0.request(((long)this.prefetch));
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                subscription0.request(((long)this.prefetch));
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(this.sourceMode != 1) {
                long v1 = this.produced + v;
                if(v1 >= ((long)this.limit)) {
                    this.produced = 0L;
                    ((Subscription)this.get()).request(v1);
                    return;
                }
                this.produced = v1;
            }
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Publisher[] sources;
    final Iterable sourcesIterable;
    final Function zipper;

    public FlowableZip(Publisher[] arr_publisher, Iterable iterable0, Function function0, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

