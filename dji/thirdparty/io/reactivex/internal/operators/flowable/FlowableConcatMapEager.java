package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableConcatMapEager extends AbstractFlowableWithUpstream {
    static final class ConcatMapEagerDelayErrorSubscriber extends AtomicInteger implements InnerQueuedSubscriberSupport, Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        volatile InnerQueuedSubscriber current;
        volatile boolean done;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        final int prefetch;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;
        final SpscLinkedArrayQueue subscribers;

        ConcatMapEagerDelayErrorSubscriber(Subscriber subscriber0, Function function0, int v, int v1, ErrorMode errorMode0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void drain() {
        }

        void drainAndCancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void innerComplete(InnerQueuedSubscriber innerQueuedSubscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void innerError(InnerQueuedSubscriber innerQueuedSubscriber0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public void innerNext(InnerQueuedSubscriber innerQueuedSubscriber0, Object object0) {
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

    final ErrorMode errorMode;
    final Function mapper;
    final int maxConcurrency;
    final int prefetch;

    public FlowableConcatMapEager(Publisher publisher0, Function function0, int v, int v1, ErrorMode errorMode0) {
        super(publisher0);
        this.mapper = function0;
        this.maxConcurrency = v;
        this.prefetch = v1;
        this.errorMode = errorMode0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

