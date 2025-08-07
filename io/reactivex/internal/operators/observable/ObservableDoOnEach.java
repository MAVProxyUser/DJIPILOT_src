package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

public final class ObservableDoOnEach extends AbstractObservableWithUpstream {
    static final class DoOnEachObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        final Action niT;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;
        Disposable upstream;

        DoOnEachObserver(Observer observer0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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

    final Action niT;
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;

    public ObservableDoOnEach(ObservableSource observableSource0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new DoOnEachObserver(observer0, this.onNext, this.onError, this.onComplete, this.niT));
    }
}

