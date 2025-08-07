package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableConcatMap extends AbstractFlowableWithUpstream {
    static abstract class BaseConcatMapSubscriber extends AtomicInteger implements ConcatMapSupport, Subscriber, Subscription {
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
        Subscription s;
        private static final long serialVersionUID;
        int sourceMode;

        BaseConcatMapSubscriber(Function function0, int v) {
        }

        abstract void drain();

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public final void innerComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                if((subscription0 instanceof QueueSubscription)) {
                    int v = ((QueueSubscription)subscription0).requestFusion(3);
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
        final Subscriber actual;
        private static final long serialVersionUID;
        final boolean veryEnd;

        ConcatMapDelayed(Subscriber subscriber0, Function function0, int v, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void drain() {
            Object object1;
            Publisher publisher0;
            Object object0;
            if(this.getAndIncrement() == 0) {
                do {
                label_1:
                    if(this.cancelled) {
                        return;
                    }
                    if(!this.active) {
                        boolean z = this.done;
                        if((z) && !this.veryEnd && ((Throwable)this.errors.get()) != null) {
                            Throwable throwable0 = this.errors.terminate();
                            this.actual.onError(throwable0);
                            return;
                        }
                        try {
                            object0 = this.queue.poll();
                        }
                        catch(Throwable throwable1) {
                            Exceptions.throwIfFatal(throwable1);
                            this.s.cancel();
                            this.errors.addThrowable(throwable1);
                            Throwable throwable2 = this.errors.terminate();
                            this.actual.onError(throwable2);
                            return;
                        }
                        int v = object0 == null ? 1 : 0;
                        if((z) && v != 0) {
                            Throwable throwable3 = this.errors.terminate();
                            if(throwable3 != null) {
                                this.actual.onError(throwable3);
                                return;
                            }
                            this.actual.onComplete();
                            return;
                        }
                        if(v != 0) {
                            goto label_64;
                        }
                        try {
                            publisher0 = (Publisher)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
                        }
                        catch(Throwable throwable4) {
                            Exceptions.throwIfFatal(throwable4);
                            this.s.cancel();
                            this.errors.addThrowable(throwable4);
                            Throwable throwable5 = this.errors.terminate();
                            this.actual.onError(throwable5);
                            return;
                        }
                        if(this.sourceMode != 1) {
                            int v1 = this.consumed + 1;
                            if(v1 == this.limit) {
                                this.consumed = 0;
                                this.s.request(((long)v1));
                            }
                            else {
                                this.consumed = v1;
                            }
                        }
                        if((publisher0 instanceof Callable)) {
                            Callable callable0 = (Callable)publisher0;
                            try {
                                object1 = callable0.call();
                            }
                            catch(Throwable throwable6) {
                                Exceptions.throwIfFatal(throwable6);
                                this.s.cancel();
                                this.errors.addThrowable(throwable6);
                                Throwable throwable7 = this.errors.terminate();
                                this.actual.onError(throwable7);
                                return;
                            }
                            if(object1 == null) {
                                goto label_1;
                            }
                            if(this.inner.isUnbounded()) {
                                this.actual.onNext(object1);
                                goto label_1;
                            }
                            this.active = true;
                            this.inner.setSubscription(new WeakScalarSubscription(object1, this.inner));
                            goto label_64;
                        }
                        this.active = true;
                        publisher0.subscribe(this.inner);
                    }
                label_64:
                    if(this.decrementAndGet() != 0) {
                        goto label_1;
                    }
                    return;
                }
                while(true);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                this.done = true;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            this.inner.request(v);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void subscribeActual() {
        }
    }

    static final class ConcatMapImmediate extends BaseConcatMapSubscriber {
        final Subscriber actual;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        ConcatMapImmediate(Subscriber subscriber0, Function function0, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.s.cancel();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$ConcatMapSupport
        public void innerNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                this.inner.cancel();
                if(this.getAndIncrement() == 0) {
                    Throwable throwable1 = this.errors.terminate();
                    this.actual.onError(throwable1);
                    return;
                }
            }
            else {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
        void subscribeActual() {
        }
    }

    static final class ConcatMapInner extends SubscriptionArbiter implements Subscriber {
        final ConcatMapSupport parent;
        long produced;
        private static final long serialVersionUID;

        ConcatMapInner(ConcatMapSupport flowableConcatMap$ConcatMapSupport0) {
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
    }

    interface ConcatMapSupport {
        void innerComplete();

        void innerError(Throwable arg1);

        void innerNext(Object arg1);
    }

    static final class WeakScalarSubscription implements Subscription {
        final Subscriber actual;
        boolean once;
        final Object value;

        WeakScalarSubscription(Object object0, Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final int prefetch;

    public FlowableConcatMap(Publisher publisher0, Function function0, int v, ErrorMode errorMode0) {
    }

    public static Subscriber subscribe(Subscriber subscriber0, Function function0, int v, ErrorMode errorMode0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap.1 {
        static final int[] $SwitchMap$io$reactivex$internal$util$ErrorMode;

        static {
        }
    }

}

