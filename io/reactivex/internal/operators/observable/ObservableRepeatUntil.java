package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRepeatUntil extends AbstractObservableWithUpstream {
    static final class RepeatUntilObserver extends AtomicInteger implements Observer {
        final Observer downstream;
        private static final long serialVersionUID;
        final ObservableSource source;
        final BooleanSupplier stop;
        final SequentialDisposable upstream;

        RepeatUntilObserver(Observer observer0, BooleanSupplier booleanSupplier0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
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
            this.upstream.replace(disposable0);
        }

        void subscribeNext() {
        }
    }

    final BooleanSupplier nkb;

    public ObservableRepeatUntil(Observable observable0, BooleanSupplier booleanSupplier0) {
        super(observable0);
        this.nkb = booleanSupplier0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        observer0.onSubscribe(sequentialDisposable0);
        new RepeatUntilObserver(observer0, this.nkb, sequentialDisposable0, this.source).subscribeNext();
    }
}

