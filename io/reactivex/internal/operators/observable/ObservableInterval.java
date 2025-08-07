package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableInterval extends Observable {
    static final class IntervalObserver extends AtomicReference implements Disposable, Runnable {
        long count;
        final Observer downstream;
        private static final long serialVersionUID;

        IntervalObserver(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
        }
    }

    final long initialDelay;
    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableInterval(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        this.initialDelay = v;
        this.period = v1;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

