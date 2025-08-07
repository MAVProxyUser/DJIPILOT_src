package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class FutureSingleObserver extends CountDownLatch implements SingleObserver, Disposable, Future {
    Throwable error;
    final AtomicReference upstream;
    Object value;

    public FutureSingleObserver() {
        super(1);
        this.upstream = new AtomicReference();
    }

    @Override
    public boolean cancel(boolean z) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override
    public Object get() throws InterruptedException, ExecutionException {
        if(this.getCount() != 0L) {
            BlockingHelper.ejB();
            this.await();
        }
        if(!this.isCancelled()) {
            Throwable throwable0 = this.error;
            if(throwable0 == null) {
                return this.value;
            }
            throw new ExecutionException(throwable0);
        }
        throw new CancellationException();
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
    }

    @Override
    public boolean isCancelled() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override
    public boolean isDone() {
    }

    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
        Disposable disposable0 = (Disposable)this.upstream.get();
        if(disposable0 == DisposableHelper.DISPOSED) {
            return;
        }
        this.value = object0;
        this.upstream.compareAndSet(disposable0, this);
        this.countDown();
    }
}

