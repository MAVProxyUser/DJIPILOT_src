package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleTimed extends AbstractObservableWithUpstream {
    static final class SampleTimedEmitLast extends SampleTimedObserver {
        private static final long serialVersionUID;
        final AtomicInteger wip;

        SampleTimedEmitLast(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
            super(observer0, v, timeUnit0, scheduler0);
            this.wip = new AtomicInteger(1);
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedObserver
        void complete() {
        }

        @Override
        public void run() {
        }
    }

    static final class SampleTimedNoLast extends SampleTimedObserver {
        private static final long serialVersionUID;

        SampleTimedNoLast(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedObserver
        void complete() {
        }

        @Override
        public void run() {
        }
    }

    static abstract class SampleTimedObserver extends AtomicReference implements Observer, Disposable, Runnable {
        final Observer downstream;
        final long period;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final AtomicReference timer;
        final TimeUnit unit;
        Disposable upstream;

        SampleTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        abstract void complete();

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emit() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.cancelTimer();
            this.complete();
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
                Disposable disposable1 = this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.period, this.period, this.unit);
                DisposableHelper.replace(this.timer, disposable1);
            }
        }
    }

    final boolean emitLast;
    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableSampleTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        SerializedObserver serializedObserver0 = new SerializedObserver(observer0);
        if(this.emitLast) {
            this.source.subscribe(new SampleTimedEmitLast(serializedObserver0, this.period, this.unit, this.scheduler));
            return;
        }
        this.source.subscribe(new SampleTimedNoLast(serializedObserver0, this.period, this.unit, this.scheduler));
    }
}

