package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableTimer extends Flowable {
    static final class IntervalOnceSubscriber extends AtomicReference implements Subscription, Runnable {
        final Subscriber actual;
        volatile boolean requested;
        private static final long serialVersionUID;

        IntervalOnceSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
            if(this.get() != DisposableHelper.DISPOSED) {
                if(this.requested) {
                    this.actual.onNext(Long.valueOf(0L));
                    this.actual.onComplete();
                }
                else {
                    MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Can\'t deliver value due to lack of requests");
                    this.actual.onError(missingBackpressureException0);
                }
                this.lazySet(EmptyDisposable.INSTANCE);
            }
        }

        public void setResource(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

