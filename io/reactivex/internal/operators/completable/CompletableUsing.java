package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableUsing extends Completable {
    static final class UsingObserver extends AtomicReference implements CompletableObserver, Disposable {
        final Consumer disposer;
        final CompletableObserver downstream;
        final boolean eager;
        private static final long serialVersionUID;
        Disposable upstream;

        UsingObserver(CompletableObserver completableObserver0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeResourceAfter() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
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

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Function niZ;
    final Callable resourceSupplier;

    public CompletableUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

