package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleUsing extends Single {
    static final class UsingSingleObserver extends AtomicReference implements SingleObserver, Disposable {
        final SingleObserver actual;
        Disposable d;
        final Consumer disposer;
        final boolean eager;
        private static final long serialVersionUID;

        UsingSingleObserver(SingleObserver singleObserver0, Object object0, boolean z, Consumer consumer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeAfter() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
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
                this.disposeAfter();
            }
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Callable resourceSupplier;
    final Function singleFunction;

    public SingleUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
        this.resourceSupplier = callable0;
        this.singleFunction = function0;
        this.disposer = consumer0;
        this.eager = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

