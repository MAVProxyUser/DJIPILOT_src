package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.disposables.Disposable;

public interface Observer {
    void onComplete();

    void onError(Throwable arg1);

    void onNext(Object arg1);

    void onSubscribe(Disposable arg1);
}

