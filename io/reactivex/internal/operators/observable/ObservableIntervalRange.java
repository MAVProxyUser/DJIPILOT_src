package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableIntervalRange extends Observable {
    static final class IntervalRangeObserver extends AtomicReference implements Disposable, Runnable {
        long count;
        final Observer downstream;
        final long end;
        private static final long serialVersionUID;

        IntervalRangeObserver(Observer observer0, long v, long v1) {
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

    final long end;
    final long initialDelay;
    final long period;
    final Scheduler scheduler;
    final long start;
    final TimeUnit unit;

    public ObservableIntervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        IntervalRangeObserver observableIntervalRange$IntervalRangeObserver0 = new IntervalRangeObserver(observer0, this.start, this.end);
        observer0.onSubscribe(observableIntervalRange$IntervalRangeObserver0);
        Scheduler scheduler0 = this.scheduler;
        if((scheduler0 instanceof TrampolineScheduler)) {
            Worker scheduler$Worker0 = scheduler0.eil();
            observableIntervalRange$IntervalRangeObserver0.setResource(scheduler$Worker0);
            scheduler$Worker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableIntervalRange$IntervalRangeObserver0, this.initialDelay, this.period, this.unit);
            return;
        }
        observableIntervalRange$IntervalRangeObserver0.setResource(scheduler0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableIntervalRange$IntervalRangeObserver0, this.initialDelay, this.period, this.unit));
    }
}

