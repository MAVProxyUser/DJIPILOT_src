package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimer extends Observable {
    static final class TimerObserver extends AtomicReference implements Disposable, Runnable {
        final Observer downstream;
        private static final long serialVersionUID;

        TimerObserver(Observer observer0) {
            this.downstream = observer0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        TimerObserver observableTimer$TimerObserver0 = new TimerObserver(observer0);
        observer0.onSubscribe(observableTimer$TimerObserver0);
        observableTimer$TimerObserver0.setResource(this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableTimer$TimerObserver0, this.delay, this.unit));
    }
}

