package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapNotification extends AbstractMaybeWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final class InnerObserver implements MaybeObserver {
            final FlatMapMaybeObserver nkW;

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
                FlatMapMaybeObserver.this.downstream.onSuccess(object0);
            }
        }

        final MaybeObserver downstream;
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onSuccessMapper;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapMaybeObserver(MaybeObserver maybeObserver0, Function function0, Function function1, Callable callable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            MaybeSource maybeSource0;
            try {
                maybeSource0 = (MaybeSource)ObjectHelper.requireNonNull(this.onCompleteSupplier.call(), "The onCompleteSupplier returned a null MaybeSource");
            }
            catch(Exception exception0) {
                Exceptions.throwIfFatal(exception0);
                this.downstream.onError(exception0);
                return;
            }
            maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new InnerObserver(this));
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

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onSuccessMapper;

    public MaybeFlatMapNotification(MaybeSource maybeSource0, Function function0, Function function1, Callable callable0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

