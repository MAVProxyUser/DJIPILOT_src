package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRetryBiPredicate extends AbstractObservableWithUpstream {
    static final class RetryBiObserver extends AtomicInteger implements Observer {
        final Observer actual;
        final BiPredicate predicate;
        int retries;
        final SequentialDisposable sa;
        private static final long serialVersionUID;
        final ObservableSource source;

        RetryBiObserver(Observer observer0, BiPredicate biPredicate0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void subscribeNext() {
        }
    }

    final BiPredicate predicate;

    public ObservableRetryBiPredicate(Observable observable0, BiPredicate biPredicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

