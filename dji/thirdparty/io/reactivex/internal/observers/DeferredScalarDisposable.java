package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;

public class DeferredScalarDisposable extends BasicIntQueueDisposable {
    static final int DISPOSED;
    static final int FUSED_CONSUMED;
    static final int FUSED_EMPTY;
    static final int FUSED_READY;
    static final int TERMINATED;
    protected final Observer actual;
    private static final long serialVersionUID;
    protected Object value;

    public DeferredScalarDisposable(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
    }

    public final void complete() {
    }

    public final void complete(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
        this.set(4);
        this.value = null;
    }

    public final void error(Throwable throwable0) {
        if((this.get() & 54) != 0) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.lazySet(2);
        this.actual.onError(throwable0);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
    public final int requestFusion(int v) {
    }

    public final boolean tryDispose() {
    }
}

