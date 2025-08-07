package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.disposables.Disposable;

public interface SingleObserver {
    void onError(Throwable arg1);

    void onSubscribe(Disposable arg1);

    void onSuccess(Object arg1);
}

