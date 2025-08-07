package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithMaybe extends AbstractObservableWithUpstream {
    static final class ConcatWithObserver extends AtomicReference implements MaybeObserver, Observer, Disposable {
        final Observer downstream;
        boolean inMaybe;
        MaybeSource other;
        private static final long serialVersionUID;

        ConcatWithObserver(Observer observer0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource other;

    public ObservableConcatWithMaybe(Observable observable0, MaybeSource maybeSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new ConcatWithObserver(observer0, this.other));
    }
}

