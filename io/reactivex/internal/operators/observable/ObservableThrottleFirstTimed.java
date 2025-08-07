package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableThrottleFirstTimed extends AbstractObservableWithUpstream {
    static final class DebounceTimedObserver extends AtomicReference implements Observer, Disposable, Runnable {
        boolean done;
        final Observer downstream;
        volatile boolean gate;
        private static final long serialVersionUID;
        final long timeout;
        final TimeUnit unit;
        Disposable upstream;
        final Worker worker;

        DebounceTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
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
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public ObservableThrottleFirstTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        ObservableSource observableSource0 = this.source;
        SerializedObserver serializedObserver0 = new SerializedObserver(observer0);
        Worker scheduler$Worker0 = this.scheduler.eil();
        observableSource0.subscribe(new DebounceTimedObserver(serializedObserver0, this.timeout, this.unit, scheduler$Worker0));
    }
}

