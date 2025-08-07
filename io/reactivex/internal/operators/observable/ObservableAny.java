package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;

public final class ObservableAny extends AbstractObservableWithUpstream {
    static final class AnyObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        final Predicate predicate;
        Disposable upstream;

        AnyObserver(Observer observer0, Predicate predicate0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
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

    final Predicate predicate;

    public ObservableAny(ObservableSource observableSource0, Predicate predicate0) {
        super(observableSource0);
        this.predicate = predicate0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

