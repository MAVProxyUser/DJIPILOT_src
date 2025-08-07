package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayDeque;

public final class ObservableTakeLast extends AbstractObservableWithUpstream {
    static final class TakeLastObserver extends ArrayDeque implements Observer, Disposable {
        volatile boolean cancelled;
        final int count;
        final Observer downstream;
        private static final long serialVersionUID;
        Disposable upstream;

        TakeLastObserver(Observer observer0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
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

    final int count;

    public ObservableTakeLast(ObservableSource observableSource0, int v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

