package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeUsing extends Maybe {
    static final class UsingObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;
        final Consumer disposer;
        final boolean eager;
        private static final long serialVersionUID;

        UsingObserver(MaybeObserver maybeObserver0, Object object0, Consumer consumer0, boolean z) {
            super(object0);
            this.actual = maybeObserver0;
            this.disposer = consumer0;
            this.eager = z;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeResourceAfter() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.d, disposable0)) {
                this.d = disposable0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            this.d = DisposableHelper.DISPOSED;
            if(this.eager) {
                Object object1 = this.getAndSet(this);
                if(object1 != this) {
                    try {
                        this.disposer.accept(object1);
                        goto label_12;
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.actual.onError(throwable0);
                    }
                }
                return;
            }
        label_12:
            this.actual.onSuccess(object0);
            if(!this.eager) {
                this.disposeResourceAfter();
            }
        }
    }

    final boolean eager;
    final Consumer resourceDisposer;
    final Callable resourceSupplier;
    final Function sourceSupplier;

    public MaybeUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

