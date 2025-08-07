package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class CancellableDisposable extends AtomicReference implements Disposable {
    private static final long serialVersionUID;

    public CancellableDisposable(Cancellable cancellable0) {
        super(cancellable0);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
        if(this.get() != null) {
            Cancellable cancellable0 = (Cancellable)this.getAndSet(null);
            if(cancellable0 != null) {
                try {
                    cancellable0.cancel();
                }
                catch(Exception exception0) {
                    Exceptions.throwIfFatal(exception0);
                    RxJavaPlugins.onError(exception0);
                }
                return;
            }
        }
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }
}

