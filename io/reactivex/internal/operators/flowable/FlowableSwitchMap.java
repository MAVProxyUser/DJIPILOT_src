package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSwitchMap extends AbstractFlowableWithUpstream {
    static final class SwitchMapInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        final int bufferSize;
        volatile boolean done;
        int fusionMode;
        final long index;
        final SwitchMapSubscriber parent;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;

        SwitchMapInnerSubscriber(SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0, long v, int v1) {
        }

        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0 = this.parent;
            if(this.index == flowableSwitchMap$SwitchMapSubscriber0.unique) {
                this.done = true;
                flowableSwitchMap$SwitchMapSubscriber0.drain();
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0 = this.parent;
            if(this.index == flowableSwitchMap$SwitchMapSubscriber0.unique) {
                if(this.fusionMode == 0 && !this.queue.offer(object0)) {
                    this.onError(new MissingBackpressureException("Queue full?!"));
                    return;
                }
                flowableSwitchMap$SwitchMapSubscriber0.drain();
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    static final class SwitchMapSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final AtomicReference active;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber downstream;
        final AtomicThrowable error;
        final Function mapper;
        static final SwitchMapInnerSubscriber nko;
        final AtomicLong requested;
        private static final long serialVersionUID;
        volatile long unique;
        Subscription upstream;

        static {
        }

        SwitchMapSubscriber(Subscriber subscriber0, Function function0, int v, boolean z) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void disposeInner() {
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

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;

    public FlowableSwitchMap(Flowable flowable0, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

