package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.CountDownLatch;

public abstract class BlockingBaseObserver extends CountDownLatch implements Observer, Disposable {
    volatile boolean cancelled;
    Disposable d;
    Throwable error;
    Object value;

    public BlockingBaseObserver() {
        super(1);
    }

    public final Object blockingGet() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public final void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
        this.d = disposable0;
        if(this.cancelled) {
            disposable0.dispose();
        }
    }
}

