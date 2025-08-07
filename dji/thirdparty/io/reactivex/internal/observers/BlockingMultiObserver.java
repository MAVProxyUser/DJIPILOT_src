package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class BlockingMultiObserver extends CountDownLatch implements CompletableObserver, MaybeObserver, SingleObserver {
    volatile boolean cancelled;
    Disposable d;
    Throwable error;
    Object value;

    public boolean blockingAwait(long v, TimeUnit timeUnit0) {
    }

    public Object blockingGet() {
    }

    public Object blockingGet(Object object0) {
    }

    public Throwable blockingGetError() {
    }

    public Throwable blockingGetError(long v, TimeUnit timeUnit0) {
    }

    void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

