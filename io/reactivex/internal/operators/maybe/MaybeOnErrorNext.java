package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeOnErrorNext extends AbstractMaybeWithUpstream {
    static final class OnErrorNextMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class NextMaybeObserver implements MaybeObserver {
            final MaybeObserver downstream;
            final AtomicReference upstream;

            NextMaybeObserver(MaybeObserver maybeObserver0, AtomicReference atomicReference0) {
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

        final boolean allowFatal;
        final MaybeObserver downstream;
        final Function resumeFunction;
        private static final long serialVersionUID;

        OnErrorNextMaybeObserver(MaybeObserver maybeObserver0, Function function0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            this.downstream.onComplete();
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

    final boolean allowFatal;
    final Function resumeFunction;

    public MaybeOnErrorNext(MaybeSource maybeSource0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

