package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableThrottleFirstTimed extends AbstractFlowableWithUpstream {
    static final class DebounceTimedSubscriber extends AtomicLong implements FlowableSubscriber, Runnable, Subscription {
        boolean done;
        final Subscriber downstream;
        volatile boolean gate;
        private static final long serialVersionUID;
        final long timeout;
        final SequentialDisposable timer;
        final TimeUnit unit;
        Subscription upstream;
        final Worker worker;

        DebounceTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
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

        @Override
        public void run() {
            this.gate = false;
        }
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableThrottleFirstTimed(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

