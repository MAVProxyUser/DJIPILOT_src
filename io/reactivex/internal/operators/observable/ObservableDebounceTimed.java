package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableDebounceTimed extends AbstractObservableWithUpstream {
    static final class DebounceEmitter extends AtomicReference implements Disposable, Runnable {
        final long idx;
        final AtomicBoolean once;
        final DebounceTimedObserver parent;
        private static final long serialVersionUID;
        final Object value;

        DebounceEmitter(Object object0, long v, DebounceTimedObserver observableDebounceTimed$DebounceTimedObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
        }
    }

    static final class DebounceTimedObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        volatile long index;
        final long timeout;
        Disposable timer;
        final TimeUnit unit;
        Disposable upstream;
        final Worker worker;

        DebounceTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Object object0, DebounceEmitter observableDebounceTimed$DebounceEmitter0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.worker.isDisposed();
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            long v = this.index + 1L;
            this.index = v;
            Disposable disposable0 = this.timer;
            if(disposable0 != null) {
                disposable0.dispose();
            }
            DebounceEmitter observableDebounceTimed$DebounceEmitter0 = new DebounceEmitter(object0, v, this);
            this.timer = observableDebounceTimed$DebounceEmitter0;
            observableDebounceTimed$DebounceEmitter0.setResource(this.worker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableDebounceTimed$DebounceEmitter0, this.timeout, this.unit));
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public ObservableDebounceTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        super(observableSource0);
        this.timeout = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

