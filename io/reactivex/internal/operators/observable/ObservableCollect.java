package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import java.util.concurrent.Callable;

public final class ObservableCollect extends AbstractObservableWithUpstream {
    static final class CollectObserver implements Observer, Disposable {
        final BiConsumer collector;
        boolean done;
        final Observer downstream;
        final Object u;
        Disposable upstream;

        CollectObserver(Observer observer0, Object object0, BiConsumer biConsumer0) {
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

    final BiConsumer collector;
    final Callable initialSupplier;

    public ObservableCollect(ObservableSource observableSource0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

