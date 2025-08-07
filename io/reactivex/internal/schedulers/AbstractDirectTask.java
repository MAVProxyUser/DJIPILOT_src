package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

abstract class AbstractDirectTask extends AtomicReference implements Disposable, SchedulerRunnableIntrospection {
    protected static final FutureTask nny;
    protected static final FutureTask nnz;
    protected final Runnable runnable;
    protected Thread runner;
    private static final long serialVersionUID;

    static {
    }

    AbstractDirectTask(Runnable runnable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.schedulers.SchedulerRunnableIntrospection
    public Runnable getWrappedRunnable() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    public final void setFuture(Future future0) {
    }
}

