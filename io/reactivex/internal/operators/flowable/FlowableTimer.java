package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTimer extends Flowable {
    static final class TimerSubscriber extends AtomicReference implements Runnable, Subscription {
        final Subscriber downstream;
        volatile boolean requested;
        private static final long serialVersionUID;

        TimerSubscriber(Subscriber subscriber0) {
            this.downstream = subscriber0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.dispose(this);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        TimerSubscriber flowableTimer$TimerSubscriber0 = new TimerSubscriber(subscriber0);
        subscriber0.onSubscribe(flowableTimer$TimerSubscriber0);
        flowableTimer$TimerSubscriber0.setResource(this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableTimer$TimerSubscriber0, this.delay, this.unit));
    }
}

