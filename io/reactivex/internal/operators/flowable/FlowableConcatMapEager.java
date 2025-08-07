package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapEager extends AbstractFlowableWithUpstream {
    static final class ConcatMapEagerDelayErrorSubscriber extends AtomicInteger implements FlowableSubscriber, InnerQueuedSubscriberSupport, Subscription {
        volatile boolean cancelled;
        volatile InnerQueuedSubscriber current;
        volatile boolean done;
        final Subscriber downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        final int prefetch;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final SpscLinkedArrayQueue subscribers;
        Subscription upstream;

        ConcatMapEagerDelayErrorSubscriber(Subscriber subscriber0, Function function0, int v, int v1, ErrorMode errorMode0) {
        }

        @Override  // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedSubscriber innerQueuedSubscriber0) {
            innerQueuedSubscriber0.setDone();
            this.drain();
        }

        @Override  // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedSubscriber innerQueuedSubscriber0, Object object0) {
        }

        @Override  // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedSubscriber innerQueuedSubscriber0, Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        @Override  // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void drain() {
        }

        void drainAndCancel() {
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

    final ErrorMode errorMode;
    final Function mapper;
    final int maxConcurrency;
    final int prefetch;

    public FlowableConcatMapEager(Flowable flowable0, Function function0, int v, int v1, ErrorMode errorMode0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

