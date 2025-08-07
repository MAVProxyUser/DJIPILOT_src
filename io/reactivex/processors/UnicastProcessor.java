package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class UnicastProcessor extends FlowableProcessor {
    final class UnicastQueueSubscription extends BasicIntQueueSubscription {
        private static final long serialVersionUID;

        UnicastQueueSubscription(UnicastProcessor unicastProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            if((v & 2) != 0) {
                UnicastProcessor.this.enableOperatorFusion = true;
                return 2;
            }
            return 0;
        }
    }

    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    boolean enableOperatorFusion;
    Throwable error;
    final AtomicReference npE;
    final BasicIntQueueSubscription npF;
    final AtomicReference onTerminate;
    final AtomicBoolean once;
    final SpscLinkedArrayQueue queue;
    final AtomicLong requested;

    UnicastProcessor(int v) {
    }

    UnicastProcessor(int v, Runnable runnable0) {
    }

    UnicastProcessor(int v, Runnable runnable0, boolean z) {
    }

    @CheckReturnValue
    public static UnicastProcessor WC(int v) {
        return new UnicastProcessor(v);
    }

    void Wwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
        int v = 1;
        int v1 = this.delayError ^ 1;
        do {
            if(this.cancelled) {
                spscLinkedArrayQueue0.clear();
                this.npE.lazySet(null);
                return;
            }
            boolean z = this.done;
            if(v1 != 0 && (z) && this.error != null) {
                spscLinkedArrayQueue0.clear();
                this.npE.lazySet(null);
                subscriber0.onError(this.error);
                return;
            }
            subscriber0.onNext(null);
            if(z) {
                this.npE.lazySet(null);
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    subscriber0.onError(throwable0);
                    return;
                }
                subscriber0.onComplete();
                return;
            }
            v = this.npF.addAndGet(-v);
        }
        while(v != 0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static UnicastProcessor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static UnicastProcessor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0, boolean z) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
    }

    void doTerminate() {
    }

    void drain() {
    }

    public static UnicastProcessor ekJ() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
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

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
        if(!this.done && !this.cancelled) {
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
            return;
        }
        subscription0.cancel();
    }

    public static UnicastProcessor xc(boolean z) {
    }
}

