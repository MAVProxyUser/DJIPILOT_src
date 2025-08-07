package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableUsing extends Completable {
    static final class UsingObserver extends AtomicReference implements CompletableObserver, Disposable {
        final CompletableObserver actual;
        Disposable d;
        final Consumer disposer;
        final boolean eager;
        private static final long serialVersionUID;

        UsingObserver(CompletableObserver completableObserver0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeResourceAfter() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Function completableFunction;
    final Consumer disposer;
    final boolean eager;
    final Callable resourceSupplier;

    public CompletableUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
        this.resourceSupplier = callable0;
        this.completableFunction = function0;
        this.disposer = consumer0;
        this.eager = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

