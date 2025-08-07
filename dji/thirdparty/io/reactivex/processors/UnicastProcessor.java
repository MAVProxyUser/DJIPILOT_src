package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class UnicastProcessor extends FlowableProcessor {
    final class UnicastQueueSubscription extends BasicIntQueueSubscription {
        private static final long serialVersionUID;

        UnicastQueueSubscription(UnicastProcessor unicastProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return UnicastProcessor.this.queue.isEmpty();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(UnicastProcessor.this.requested, v);
                UnicastProcessor.this.drain();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final AtomicReference actual;
    volatile boolean cancelled;
    volatile boolean done;
    boolean enableOperatorFusion;
    Throwable error;
    final AtomicReference onTerminate;
    final AtomicBoolean once;
    final SpscLinkedArrayQueue queue;
    final AtomicLong requested;
    final BasicIntQueueSubscription wip;

    UnicastProcessor(int v) {
        this.queue = new SpscLinkedArrayQueue(ObjectHelper.verifyPositive(v, "capacityHint"));
        this.onTerminate = new AtomicReference();
        this.actual = new AtomicReference();
        this.once = new AtomicBoolean();
        this.wip = new UnicastQueueSubscription(this);
        this.requested = new AtomicLong();
    }

    UnicastProcessor(int v, Runnable runnable0) {
    }

    boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        if(this.cancelled) {
            spscLinkedArrayQueue0.clear();
            this.actual.lazySet(null);
            return true;
        }
        if((z) && (z1)) {
            Throwable throwable0 = this.error;
            this.actual.lazySet(null);
            if(throwable0 != null) {
                subscriber0.onError(throwable0);
                return true;
            }
            subscriber0.onComplete();
            return true;
        }
        return false;
    }

    public static UnicastProcessor create() {
        return new UnicastProcessor(UnicastProcessor.bufferSize());
    }

    public static UnicastProcessor create(int v) {
    }

    public static UnicastProcessor create(int v, Runnable runnable0) {
        return new UnicastProcessor(v, runnable0);
    }

    void doTerminate() {
    }

    void drain() {
    }

    void drainFused(Subscriber subscriber0) {
    }

    void drainRegular(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return this.actual.get() != null;
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
        return (this.done) && this.error != null;
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
        if(!this.done && !this.cancelled) {
            if(throwable0 == null) {
                throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.error = throwable0;
            this.done = true;
            this.doTerminate();
            this.drain();
            return;
        }
        RxJavaPlugins.onError(throwable0);
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

