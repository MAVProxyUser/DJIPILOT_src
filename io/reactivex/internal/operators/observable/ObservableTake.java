package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public final class ObservableTake extends AbstractObservableWithUpstream {
    static final class TakeObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        long remaining;
        Disposable upstream;

        TakeObserver(Observer observer0, long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onComplete();
            }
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

    final long limit;

    public ObservableTake(ObservableSource observableSource0, long v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

