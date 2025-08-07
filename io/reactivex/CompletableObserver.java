package io.reactivex;

import io.reactivex.disposables.Disposable;

public interface CompletableObserver {
    void onComplete();

    void onError(Throwable arg1);

    void onSubscribe(Disposable arg1);
}

