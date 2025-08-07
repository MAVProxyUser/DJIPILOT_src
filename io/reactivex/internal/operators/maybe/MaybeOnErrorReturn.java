package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;

public final class MaybeOnErrorReturn extends AbstractMaybeWithUpstream {
    static final class OnErrorReturnMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        Disposable upstream;
        final Function valueSupplier;

        OnErrorReturnMaybeObserver(MaybeObserver maybeObserver0, Function function0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
            this.downstream.onSuccess(object0);
        }
    }

    final Function valueSupplier;

    public MaybeOnErrorReturn(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

