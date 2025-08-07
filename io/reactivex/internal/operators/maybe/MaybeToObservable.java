package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import io.reactivex.internal.observers.DeferredScalarDisposable;

public final class MaybeToObservable extends Observable implements HasUpstreamMaybeSource {
    static final class MaybeToObservableObserver extends DeferredScalarDisposable implements MaybeObserver {
        private static final long serialVersionUID;
        Disposable upstream;

        MaybeToObservableObserver(Observer observer0) {
        }

        @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
        public void dispose() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource source;

    public MaybeToObservable(MaybeSource maybeSource0) {
        this.source = maybeSource0;
    }

    public static MaybeObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
        return new MaybeToObservableObserver(observer0);
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource eiL() {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

