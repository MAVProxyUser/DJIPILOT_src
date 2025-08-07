package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicInteger;

public final class MaybeDoFinally extends AbstractMaybeWithUpstream {
    static final class DoFinallyObserver extends AtomicInteger implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final Action onFinally;
        private static final long serialVersionUID;
        Disposable upstream;

        DoFinallyObserver(MaybeObserver maybeObserver0, Action action0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void eiP() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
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

    final Action onFinally;

    public MaybeDoFinally(MaybeSource maybeSource0, Action action0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

