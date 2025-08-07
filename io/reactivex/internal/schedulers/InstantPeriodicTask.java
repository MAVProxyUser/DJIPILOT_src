package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

final class InstantPeriodicTask implements Disposable, Callable {
    final ExecutorService executor;
    final Runnable nnS;
    final AtomicReference nnT;
    final AtomicReference nnU;
    static final FutureTask nnV;
    Thread runner;

    static {
    }

    InstantPeriodicTask(Runnable runnable0, ExecutorService executorService0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
        do {
            Future future1 = (Future)this.nnU.get();
            if(future1 == InstantPeriodicTask.nnV) {
                future0.cancel(this.runner != Thread.currentThread());
                return;
            }
        }
        while(!this.nnU.compareAndSet(future1, future0));
    }

    @Override
    public Object call() throws Exception {
    }

    public Void call() throws Exception {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        Future future0 = (Future)this.nnU.getAndSet(InstantPeriodicTask.nnV);
        boolean z = true;
        if(future0 != null && future0 != InstantPeriodicTask.nnV) {
            future0.cancel(this.runner != Thread.currentThread());
        }
        Future future1 = (Future)this.nnT.getAndSet(InstantPeriodicTask.nnV);
        if(future1 != null && future1 != InstantPeriodicTask.nnV) {
            if(this.runner == Thread.currentThread()) {
                z = false;
            }
            future1.cancel(z);
        }
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }
}

