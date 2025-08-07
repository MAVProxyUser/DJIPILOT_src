package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableUnsubscribeOn extends AbstractObservableWithUpstream {
    static final class UnsubscribeObserver extends AtomicBoolean implements Observer, Disposable {
        final class DisposeTask implements Runnable {
            final UnsubscribeObserver nmz;

            @Override
            public void run() {
            }
        }

        final Observer downstream;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Disposable upstream;

        UnsubscribeObserver(Observer observer0, Scheduler scheduler0) {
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
        }
    }

    final Scheduler scheduler;

    public ObservableUnsubscribeOn(ObservableSource observableSource0, Scheduler scheduler0) {
        super(observableSource0);
        this.scheduler = scheduler0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

