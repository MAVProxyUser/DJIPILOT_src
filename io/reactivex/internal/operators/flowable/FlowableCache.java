package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCache extends AbstractFlowableWithUpstream implements FlowableSubscriber {
    static final class CacheSubscription extends AtomicInteger implements Subscription {
        final Subscriber downstream;
        long index;
        Node node;
        int offset;
        final FlowableCache parent;
        final AtomicLong requested;
        private static final long serialVersionUID;

        CacheSubscription(Subscriber subscriber0, FlowableCache flowableCache0) {
            this.downstream = subscriber0;
            this.parent = flowableCache0;
            this.node = flowableCache0.njp;
            this.requested = new AtomicLong();
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class Node {
        volatile Node njs;
        final Object[] values;

        Node(int v) {
        }
    }

    final int capacityHint;
    volatile boolean done;
    Throwable error;
    static final CacheSubscription[] njn;
    static final CacheSubscription[] njo;
    final Node njp;
    Node njq;
    int njr;
    final AtomicBoolean once;
    volatile long size;
    final AtomicReference subscribers;

    static {
        FlowableCache.njn = new CacheSubscription[0];
        FlowableCache.njo = new CacheSubscription[0];
    }

    public FlowableCache(Flowable flowable0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        CacheSubscription flowableCache$CacheSubscription0 = new CacheSubscription(subscriber0, this);
        subscriber0.onSubscribe(flowableCache$CacheSubscription0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableCache$CacheSubscription0);
        if(!this.once.get() && (this.once.compareAndSet(false, true))) {
            this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableCache$CacheSubscription0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheSubscription flowableCache$CacheSubscription0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheSubscription flowableCache$CacheSubscription0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheSubscription flowableCache$CacheSubscription0) {
    }

    long eiT() {
        return this.size;
    }

    boolean hasSubscribers() {
    }

    boolean isConnected() {
        return this.once.get();
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
        if(this.done) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        CacheSubscription[] arr_flowableCache$CacheSubscription = (CacheSubscription[])this.subscribers.getAndSet(FlowableCache.njo);
        for(int v = 0; v < arr_flowableCache$CacheSubscription.length; ++v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_flowableCache$CacheSubscription[v]);
        }
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
        subscription0.request(0x7FFFFFFFFFFFFFFFL);
    }
}

