package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class ResumeSingleObserver implements SingleObserver {
    final SingleObserver actual;
    final AtomicReference parent;

    public ResumeSingleObserver(AtomicReference atomicReference0, SingleObserver singleObserver0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

