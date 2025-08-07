package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimeoutTimed extends AbstractObservableWithUpstream {
    static final class FallbackObserver implements Observer {
        final Observer downstream;
        final AtomicReference nmx;

        FallbackObserver(Observer observer0, AtomicReference atomicReference0) {
            this.downstream = observer0;
            this.nmx = atomicReference0;
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.replace(this.nmx, disposable0);
        }
    }

    static final class TimeoutFallbackObserver extends AtomicReference implements Observer, Disposable, TimeoutSupport {
        final Observer downstream;
        ObservableSource fallback;
        final AtomicLong index;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final long timeout;
        final TimeUnit unit;
        final AtomicReference upstream;
        final Worker worker;

        TimeoutFallbackObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, ObservableSource observableSource0) {
        }

        void aP(long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this.upstream, disposable0);
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }
    }

    static final class TimeoutObserver extends AtomicLong implements Observer, Disposable, TimeoutSupport {
        final Observer downstream;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final long timeout;
        final TimeUnit unit;
        final AtomicReference upstream;
        final Worker worker;

        TimeoutObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        void aP(long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.upstream.get()));
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            long v = this.get();
            if(v != 0x7FFFFFFFFFFFFFFFL && (this.compareAndSet(v, 1L + v))) {
                ((Disposable)this.task.get()).dispose();
                this.downstream.onNext(object0);
                this.aP(1L + v);
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }
    }

    interface TimeoutSupport {
        void onTimeout(long arg1);
    }

    static final class TimeoutTask implements Runnable {
        final long idx;
        final TimeoutSupport nmy;

        TimeoutTask(long v, TimeoutSupport observableTimeoutTimed$TimeoutSupport0) {
        }

        @Override
        public void run() {
        }
    }

    final ObservableSource other;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public ObservableTimeoutTimed(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, ObservableSource observableSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

