package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ScheduledRunnable extends AtomicReferenceArray implements Disposable, Runnable, Callable {
    static final Object DISPOSED;
    static final Object DONE;
    static final int FUTURE_INDEX;
    static final int PARENT_INDEX;
    final Runnable actual;
    private static final long serialVersionUID;

    static {
    }

    public ScheduledRunnable(Runnable runnable0, DisposableContainer disposableContainer0) {
        super(2);
        this.actual = runnable0;
        this.lazySet(0, disposableContainer0);
    }

    @Override
    public Object call() {
        this.run();
        return null;
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override
    public void run() {
    }

    public void setFuture(Future future0) {
    }
}

