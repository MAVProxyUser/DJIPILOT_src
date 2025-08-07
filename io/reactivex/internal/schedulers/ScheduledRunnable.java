package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ScheduledRunnable extends AtomicReferenceArray implements Disposable, Runnable, Callable {
    static final Object DONE;
    static final int FUTURE_INDEX;
    static final int PARENT_INDEX;
    final Runnable actual;
    static final Object nof;
    static final Object nog;
    static final Object noh;
    static final int noi;
    private static final long serialVersionUID;

    static {
    }

    public ScheduledRunnable(Runnable runnable0, DisposableContainer disposableContainer0) {
    }

    @Override
    public Object call() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        Object object0 = this.get(0);
        return object0 == ScheduledRunnable.nof || object0 == ScheduledRunnable.DONE;
    }

    @Override
    public void run() {
    }

    public void setFuture(Future future0) {
    }
}

