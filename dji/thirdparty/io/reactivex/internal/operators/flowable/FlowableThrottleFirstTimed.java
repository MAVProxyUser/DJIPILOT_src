package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableThrottleFirstTimed extends AbstractFlowableWithUpstream {
    static final class DebounceTimedSubscriber extends AtomicLong implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        boolean done;
        volatile boolean gate;
        Subscription s;
        private static final long serialVersionUID;
        final long timeout;
        final SequentialDisposable timer;
        final TimeUnit unit;
        final Worker worker;

        DebounceTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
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
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this, v);
            }
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableThrottleFirstTimed(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

