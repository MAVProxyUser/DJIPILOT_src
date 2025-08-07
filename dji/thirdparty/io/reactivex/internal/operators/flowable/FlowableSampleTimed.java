package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableSampleTimed extends AbstractFlowableWithUpstream {
    static final class SampleTimedSubscriber extends AtomicReference implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        final long period;
        final AtomicLong requested;
        Subscription s;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final SequentialDisposable timer;
        final TimeUnit unit;

        SampleTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.cancelTimer();
            this.s.cancel();
        }

        void cancelTimer() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.cancelTimer();
            this.actual.onError(throwable0);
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

        @Override
        public void run() {
            Object object0 = this.getAndSet(null);
            if(object0 != null) {
                if(this.requested.get() != 0L) {
                    this.actual.onNext(object0);
                    BackpressureHelper.produced(this.requested, 1L);
                    return;
                }
                this.cancel();
                MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Couldn\'t emit value due to lack of requests!");
                this.actual.onError(missingBackpressureException0);
            }
        }
    }

    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableSampleTimed(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

