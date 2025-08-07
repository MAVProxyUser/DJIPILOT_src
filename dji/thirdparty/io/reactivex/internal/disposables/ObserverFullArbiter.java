package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;

public final class ObserverFullArbiter extends FullArbiterPad1 implements Disposable {
    final Observer actual;
    volatile boolean cancelled;
    final SpscLinkedArrayQueue queue;
    Disposable resource;
    volatile Disposable s;

    public ObserverFullArbiter(Observer observer0, Disposable disposable0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    void disposeResource() {
        Disposable disposable0 = this.resource;
        this.resource = null;
        if(disposable0 != null) {
            disposable0.dispose();
        }
    }

    void drain() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public void onComplete(Disposable disposable0) {
    }

    public void onError(Throwable throwable0, Disposable disposable0) {
    }

    public boolean onNext(Object object0, Disposable disposable0) {
    }

    public boolean setDisposable(Disposable disposable0) {
        if(this.cancelled) {
            return false;
        }
        Disposable disposable1 = this.s;
        Object object0 = NotificationLite.disposable(disposable0);
        this.queue.offer(disposable1, object0);
        this.drain();
        return true;
    }
}

