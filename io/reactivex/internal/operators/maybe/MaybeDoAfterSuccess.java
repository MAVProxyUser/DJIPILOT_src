package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public final class MaybeDoAfterSuccess extends AbstractMaybeWithUpstream {
    static final class DoAfterObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final Consumer nkQ;
        Disposable upstream;

        DoAfterObserver(MaybeObserver maybeObserver0, Consumer consumer0) {
            this.downstream = maybeObserver0;
            this.nkQ = consumer0;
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
        }
    }

    final Consumer nkQ;

    public MaybeDoAfterSuccess(MaybeSource maybeSource0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

