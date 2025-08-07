package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapObservable extends Observable {
    static final class FlatMapObserver extends AtomicReference implements MaybeObserver, Observer, Disposable {
        final Observer downstream;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapObserver(Observer observer0, Function function0) {
            this.downstream = observer0;
            this.mapper = function0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.MaybeObserver, io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapObservable(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

