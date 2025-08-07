package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;

public abstract class BasicFuseableObserver implements Observer, QueueDisposable {
    protected final Observer actual;
    protected boolean done;
    protected QueueDisposable qs;
    protected Disposable s;
    protected int sourceMode;

    public BasicFuseableObserver(Observer observer0) {
    }

    protected void afterDownstream() {
    }

    protected boolean beforeDownstream() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
        this.s.dispose();
    }

    protected final void fail(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.qs.isEmpty();
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.actual.onComplete();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }

    protected final int transitiveBoundaryFusion(int v) {
    }
}

