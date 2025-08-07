package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDoOnDispose extends Single {
    static final class DoOnDisposeObserver extends AtomicReference implements SingleObserver, Disposable {
        final SingleObserver actual;
        Disposable d;
        private static final long serialVersionUID;

        DoOnDisposeObserver(SingleObserver singleObserver0, Action action0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            this.actual.onSuccess(object0);
        }
    }

    final Action onDispose;
    final SingleSource source;

    public SingleDoOnDispose(SingleSource singleSource0, Action action0) {
        this.source = singleSource0;
        this.onDispose = action0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

