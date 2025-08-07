package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleUsing extends Single {
    static final class UsingSingleObserver extends AtomicReference implements SingleObserver, Disposable {
        final Consumer disposer;
        final SingleObserver downstream;
        final boolean eager;
        private static final long serialVersionUID;
        Disposable upstream;

        UsingSingleObserver(SingleObserver singleObserver0, Object object0, boolean z, Consumer consumer0) {
            super(object0);
            this.downstream = singleObserver0;
            this.eager = z;
            this.disposer = consumer0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeAfter() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Function nnv;
    final Callable resourceSupplier;

    public SingleUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

