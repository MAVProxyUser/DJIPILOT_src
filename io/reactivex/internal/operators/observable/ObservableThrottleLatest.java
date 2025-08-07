package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableThrottleLatest extends AbstractObservableWithUpstream {
    static final class ThrottleLatestObserver extends AtomicInteger implements Observer, Disposable, Runnable {
        volatile boolean cancelled;
        volatile boolean done;
        final Observer downstream;
        final boolean emitLast;
        Throwable error;
        final AtomicReference latest;
        private static final long serialVersionUID;
        final long timeout;
        volatile boolean timerFired;
        boolean timerRunning;
        final TimeUnit unit;
        Disposable upstream;
        final Worker worker;

        ThrottleLatestObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.worker.dispose();
            if(this.getAndIncrement() == 0) {
                this.latest.lazySet(null);
            }
        }

        void drain() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.done = true;
            this.drain();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
        }
    }

    final boolean emitLast;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public ObservableThrottleLatest(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

