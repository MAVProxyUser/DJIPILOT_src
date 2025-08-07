package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;

public final class MaybeDoOnEvent extends AbstractMaybeWithUpstream {
    static final class DoOnEventMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final BiConsumer nkR;
        Disposable upstream;

        DoOnEventMaybeObserver(MaybeObserver maybeObserver0, BiConsumer biConsumer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            try {
                this.nkR.accept(null, null);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.upstream = DisposableHelper.DISPOSED;
            try {
                this.nkR.accept(null, throwable0);
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            }
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final BiConsumer nkR;

    public MaybeDoOnEvent(MaybeSource maybeSource0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DoOnEventMaybeObserver(maybeObserver0, this.nkR));
    }
}

