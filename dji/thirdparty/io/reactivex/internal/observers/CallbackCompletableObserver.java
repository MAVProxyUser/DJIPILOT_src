package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicReference;

public final class CallbackCompletableObserver extends AtomicReference implements CompletableObserver, Disposable, Consumer {
    final Action onComplete;
    final Consumer onError;
    private static final long serialVersionUID;

    public CallbackCompletableObserver(Action action0) {
        this.onError = this;
        this.onComplete = action0;
    }

    public CallbackCompletableObserver(Consumer consumer0, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Consumer
    public void accept(Object object0) throws Exception {
    }

    public void accept(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
    }
}

