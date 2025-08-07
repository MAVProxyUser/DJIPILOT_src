package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import java.util.concurrent.atomic.AtomicReference;

public final class InnerQueuedObserver extends AtomicReference implements Observer, Disposable {
    volatile boolean done;
    int fusionMode;
    final InnerQueuedObserverSupport parent;
    final int prefetch;
    SimpleQueue queue;
    private static final long serialVersionUID;

    public InnerQueuedObserver(InnerQueuedObserverSupport innerQueuedObserverSupport0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public int fusionMode() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public boolean isDone() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
        if(this.fusionMode == 0) {
            this.parent.innerNext(this, object0);
            return;
        }
        this.parent.drain();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    public SimpleQueue queue() {
    }

    public void setDone() {
        this.done = true;
    }
}

