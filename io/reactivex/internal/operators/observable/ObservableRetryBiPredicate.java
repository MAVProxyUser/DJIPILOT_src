package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRetryBiPredicate extends AbstractObservableWithUpstream {
    static final class RetryBiObserver extends AtomicInteger implements Observer {
        final Observer downstream;
        final BiPredicate predicate;
        int retries;
        private static final long serialVersionUID;
        final ObservableSource source;
        final SequentialDisposable upstream;

        RetryBiObserver(Observer observer0, BiPredicate biPredicate0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
            this.downstream = observer0;
            this.upstream = sequentialDisposable0;
            this.source = observableSource0;
            this.predicate = biPredicate0;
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

    final BiPredicate predicate;

    public ObservableRetryBiPredicate(Observable observable0, BiPredicate biPredicate0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

