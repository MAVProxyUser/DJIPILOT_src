package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRetryPredicate extends AbstractObservableWithUpstream {
    static final class RepeatObserver extends AtomicInteger implements Observer {
        final Observer actual;
        final Predicate predicate;
        long remaining;
        final SequentialDisposable sa;
        private static final long serialVersionUID;
        final ObservableSource source;

        RepeatObserver(Observer observer0, long v, Predicate predicate0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            this.actual.onNext(object0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void subscribeNext() {
        }
    }

    final long count;
    final Predicate predicate;

    public ObservableRetryPredicate(Observable observable0, long v, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

