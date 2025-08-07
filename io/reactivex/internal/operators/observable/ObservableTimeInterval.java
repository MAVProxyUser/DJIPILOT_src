package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public final class ObservableTimeInterval extends AbstractObservableWithUpstream {
    static final class TimeIntervalObserver implements Observer, Disposable {
        final Observer downstream;
        long lastTime;
        final Scheduler scheduler;
        final TimeUnit unit;
        Disposable upstream;

        TimeIntervalObserver(Observer observer0, TimeUnit timeUnit0, Scheduler scheduler0) {
            this.downstream = observer0;
            this.scheduler = scheduler0;
            this.unit = timeUnit0;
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
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableTimeInterval(ObservableSource observableSource0, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

