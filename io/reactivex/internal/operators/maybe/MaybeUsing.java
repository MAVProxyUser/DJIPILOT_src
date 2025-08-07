package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeUsing extends Maybe {
    static final class UsingObserver extends AtomicReference implements MaybeObserver, Disposable {
        final Consumer disposer;
        final MaybeObserver downstream;
        final boolean eager;
        private static final long serialVersionUID;
        Disposable upstream;

        UsingObserver(MaybeObserver maybeObserver0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeResourceAfter() {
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
            this.upstream = DisposableHelper.DISPOSED;
            if(this.eager) {
                Object object0 = this.getAndSet(this);
                if(object0 != this) {
                    try {
                        this.disposer.accept(object0);
                    }
                    catch(Throwable throwable1) {
                        Exceptions.throwIfFatal(throwable1);
                        throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                    }
                    goto label_12;
                }
                return;
            }
        label_12:
            this.downstream.onError(throwable0);
            if(!this.eager) {
                this.disposeResourceAfter();
            }
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final boolean eager;
    final Function nks;
    final Consumer nlj;
    final Callable resourceSupplier;

    public MaybeUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

