package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMap extends AbstractFlowableWithUpstream {
    static abstract class BaseConcatMapSubscriber extends AtomicInteger implements FlowableSubscriber, ConcatMapSupport, Subscription {
        volatile boolean active;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final AtomicThrowable errors;
        final ConcatMapInner inner;
        final int limit;
        final Function mapper;
        final int prefetch;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;
        Subscription upstream;

        BaseConcatMapSubscriber(Function function0, int v) {
            this.mapper = function0;
            this.prefetch = v;
            this.limit = v - (v >> 2);
            this.inner = new ConcatMapInner(this);
            this.errors = new AtomicThrowable();
        }

        abstract void drain();

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public final void innerComplete() {
            this.active = false;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
            if(this.sourceMode != 2 && !this.queue.offer(object0)) {
                this.upstream.cancel();
                this.onError(new IllegalStateException("Queue full?!"));
                return;
            }
            this.drain();
        }

        @Override  // io.reactivex.FlowableSubscriber
        public final void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                if((subscription0 instanceof QueueSubscription)) {
                    int v = ((QueueSubscription)subscription0).requestFusion(7);
                    if(v == 1) {
                        this.sourceMode = 1;
                        this.queue = (QueueSubscription)subscription0;
                        this.done = true;
                        this.subscribeActual();
                        this.drain();
                        return;
                    }
                    if(v == 2) {
                        this.sourceMode = 2;
                        this.queue = (QueueSubscription)subscription0;
                        this.subscribeActual();
                        subscription0.request(((long)this.prefetch));
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.subscribeActual();
                subscription0.request(((long)this.prefetch));
            }
        }

        abstract void subscribeActual();
    }

    static final class ConcatMapDelayed extends BaseConcatMapSubscriber {
        final Subscriber downstream;
        private static final long serialVersionUID;
        final boolean veryEnd;

        ConcatMapDelayed(Subscriber subscriber0, Function function0, int v, boolean z) {
            super(function0, v);
            this.downstream = subscriber0;
            this.veryEnd = z;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
            }
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                if(!this.veryEnd) {
                    this.upstream.cancel();
                    this.done = true;
                }
                this.active = false;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                this.done = true;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void subscribeActual() {
        }
    }

    static final class ConcatMapImmediate extends BaseConcatMapSubscriber {
        final Subscriber downstream;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        ConcatMapImmediate(Subscriber subscriber0, Function function0, int v) {
            super(function0, v);
            this.downstream = subscriber0;
            this.wip = new AtomicInteger();
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                this.upstream.cancel();
                if(this.getAndIncrement() == 0) {
                    Throwable throwable1 = this.errors.terminate();
                    this.downstream.onError(throwable1);
                    return;
                }
            }
            else {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerNext(Object object0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void subscribeActual() {
        }
    }

    static final class ConcatMapInner extends SubscriptionArbiter implements FlowableSubscriber {
        final ConcatMapSupport parent;
        long produced;
        private static final long serialVersionUID;

        ConcatMapInner(ConcatMapSupport flowableConcatMap$ConcatMapSupport0) {
            super(false);
            this.parent = flowableConcatMap$ConcatMapSupport0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            long v = this.produced;
            if(v != 0L) {
                this.produced = 0L;
                this.produced(v);
            }
            this.parent.innerComplete();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            long v = this.produced;
            if(v != 0L) {
                this.produced = 0L;
                this.produced(v);
            }
            this.parent.innerError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    interface ConcatMapSupport {
        void innerComplete();

        void innerError(Throwable arg1);

        void innerNext(Object arg1);
    }

    static final class WeakScalarSubscription implements Subscription {
        final Subscriber downstream;
        boolean once;
        final Object value;

        WeakScalarSubscription(Object object0, Subscriber subscriber0) {
            this.value = object0;
            this.downstream = subscriber0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final int prefetch;

    public FlowableConcatMap(Flowable flowable0, Function function0, int v, ErrorMode errorMode0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static Subscriber Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Function function0, int v, ErrorMode errorMode0) {
    }

    class io.reactivex.internal.operators.flowable.FlowableConcatMap.1 {
        static final int[] $SwitchMap$io$reactivex$internal$util$ErrorMode;

        static {
        }
    }

}

