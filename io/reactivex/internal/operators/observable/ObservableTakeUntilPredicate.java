package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;

public final class ObservableTakeUntilPredicate extends AbstractObservableWithUpstream {
    static final class TakeUntilPredicateObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        final Predicate predicate;
        Disposable upstream;

        TakeUntilPredicateObserver(Observer observer0, Predicate predicate0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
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

    public ObservableTakeUntilPredicate(ObservableSource observableSource0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

