package io.reactivex;

import io.reactivex.disposables.Disposable;

public interface SingleObserver {
    void onError(Throwable arg1);

    void onSubscribe(Disposable arg1);

    void onSuccess(Object arg1);
}

