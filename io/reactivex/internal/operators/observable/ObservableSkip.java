package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

public final class ObservableSkip extends AbstractObservableWithUpstream {
    static final class SkipObserver implements Observer, Disposable {
        final Observer downstream;
        long remaining;
        Disposable upstream;

        SkipObserver(Observer observer0, long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            long v = this.remaining;
            if(v != 0L) {
                this.remaining = v - 1L;
                return;
            }
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final long n;

    public ObservableSkip(ObservableSource observableSource0, long v) {
        super(observableSource0);
        this.n = v;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

