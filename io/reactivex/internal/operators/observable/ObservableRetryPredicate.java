package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRetryPredicate extends AbstractObservableWithUpstream {
    static final class RepeatObserver extends AtomicInteger implements Observer {
        final Observer downstream;
        final Predicate predicate;
        long remaining;
        private static final long serialVersionUID;
        final ObservableSource source;
        final SequentialDisposable upstream;

        RepeatObserver(Observer observer0, long v, Predicate predicate0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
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

        void subscribeNext() {
        }
    }

    final long count;
    final Predicate predicate;

    public ObservableRetryPredicate(Observable observable0, long v, Predicate predicate0) {
        super(observable0);
        this.predicate = predicate0;
        this.count = v;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

