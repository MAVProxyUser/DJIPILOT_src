package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableAndThenObservable extends Observable {
    static final class AndThenObservableObserver extends AtomicReference implements CompletableObserver, Observer, Disposable {
        final Observer downstream;
        ObservableSource other;
        private static final long serialVersionUID;

        AndThenObservableObserver(Observer observer0, ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource other;
    final CompletableSource source;

    public CompletableAndThenObservable(CompletableSource completableSource0, ObservableSource observableSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

