package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableFlattenIterable extends AbstractObservableWithUpstream {
    static final class FlattenIterableObserver implements Observer, Disposable {
        final Observer downstream;
        final Function mapper;
        Disposable upstream;

        FlattenIterableObserver(Observer observer0, Function function0) {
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
            if(this.upstream == DisposableHelper.DISPOSED) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final Function mapper;

    public ObservableFlattenIterable(ObservableSource observableSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

