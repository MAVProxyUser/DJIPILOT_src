package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleOnSubscribe;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.internal.disposables.CancellableDisposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCreate extends Single {
    static final class Emitter extends AtomicReference implements SingleEmitter, Disposable {
        final SingleObserver actual;
        private static final long serialVersionUID;

        Emitter(SingleObserver singleObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleEmitter, dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.SingleEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleEmitter
        public void onSuccess(Object object0) {
            if(this.get() != DisposableHelper.DISPOSED) {
                Disposable disposable0 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
                if(disposable0 != DisposableHelper.DISPOSED) {
                    if(object0 == null) {
                        try {
                            NullPointerException nullPointerException0 = new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
                            this.actual.onError(nullPointerException0);
                            goto label_13;
                        label_7:
                            this.actual.onSuccess(object0);
                        }
                        catch(Throwable throwable0) {
                            if(disposable0 != null) {
                                disposable0.dispose();
                            }
                            throw throwable0;
                        }
                    }
                    else {
                        goto label_7;
                    }
                label_13:
                    if(disposable0 != null) {
                        disposable0.dispose();
                        return;
                    }
                }
            }
        }

        @Override  // dji.thirdparty.io.reactivex.SingleEmitter
        public void setCancellable(Cancellable cancellable0) {
            this.setDisposable(new CancellableDisposable(cancellable0));
        }

        @Override  // dji.thirdparty.io.reactivex.SingleEmitter
        public void setDisposable(Disposable disposable0) {
        }
    }

    final SingleOnSubscribe source;

    public SingleCreate(SingleOnSubscribe singleOnSubscribe0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

