package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableInterval extends Flowable {
    static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {
        final Subscriber actual;
        long count;
        final AtomicReference resource;
        private static final long serialVersionUID;

        IntervalSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
            DisposableHelper.setOnce(this.resource, disposable0);
        }
    }

    final long initialDelay;
    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableInterval(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        this.initialDelay = v;
        this.period = v1;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        IntervalSubscriber flowableInterval$IntervalSubscriber0 = new IntervalSubscriber(subscriber0);
        subscriber0.onSubscribe(flowableInterval$IntervalSubscriber0);
        flowableInterval$IntervalSubscriber0.setResource(this.scheduler.schedulePeriodicallyDirect(flowableInterval$IntervalSubscriber0, this.initialDelay, this.period, this.unit));
    }
}

