package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCallbackObserver extends AtomicReference implements MaybeObserver, Disposable {
    final Action onComplete;
    final Consumer onError;
    final Consumer onSuccess;
    private static final long serialVersionUID;

    public MaybeCallbackObserver(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((Disposable)this.get()));
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onSuccess(Object object0) {
    }
}

