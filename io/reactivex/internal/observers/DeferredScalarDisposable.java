package io.reactivex.internal.observers;

import io.reactivex.Observer;

public class DeferredScalarDisposable extends BasicIntQueueDisposable {
    static final int DISPOSED;
    static final int FUSED_CONSUMED;
    static final int FUSED_EMPTY;
    static final int FUSED_READY;
    static final int TERMINATED;
    protected final Observer downstream;
    private static final long serialVersionUID;
    protected Object value;

    public DeferredScalarDisposable(Observer observer0) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
    }

    public final void complete() {
    }

    public final void complete(Object object0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        this.set(4);
        this.value = null;
    }

    public final void error(Throwable throwable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return this.get() != 16;
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() throws Exception {
    }

    @Override  // io.reactivex.internal.fuseable.QueueFuseable
    public final int requestFusion(int v) {
        if((v & 2) != 0) {
            this.lazySet(8);
            return 2;
        }
        return 0;
    }

    public final boolean tryDispose() {
    }
}

