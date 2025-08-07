package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Cancellable;

public interface SingleEmitter {
    boolean isDisposed();

    void onError(Throwable arg1);

    void onSuccess(Object arg1);

    void setCancellable(Cancellable arg1);

    void setDisposable(Disposable arg1);
}

