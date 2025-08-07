package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.observers.SerializedObserver;

public final class ObservableSkipUntil extends AbstractObservableWithUpstream {
    final class SkipUntil implements Observer {
        final ArrayCompositeDisposable nmp;
        final SkipUntilObserver nmq;
        final SerializedObserver nmr;
        final ObservableSkipUntil nms;
        Disposable upstream;

        SkipUntil(ObservableSkipUntil observableSkipUntil0, ArrayCompositeDisposable arrayCompositeDisposable0, SkipUntilObserver observableSkipUntil$SkipUntilObserver0, SerializedObserver serializedObserver0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.nmq.notSkipping = true;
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

    static final class SkipUntilObserver implements Observer {
        final Observer downstream;
        final ArrayCompositeDisposable nmp;
        volatile boolean notSkipping;
        boolean notSkippingLocal;
        Disposable upstream;

        SkipUntilObserver(Observer observer0, ArrayCompositeDisposable arrayCompositeDisposable0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.nmp.dispose();
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource other;

    public ObservableSkipUntil(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

