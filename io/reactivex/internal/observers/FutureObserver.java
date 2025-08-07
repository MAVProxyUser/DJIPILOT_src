package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class FutureObserver extends CountDownLatch implements Observer, Disposable, Future {
    Throwable error;
    final AtomicReference upstream;
    Object value;

    @Override
    public boolean cancel(boolean z) {
        Disposable disposable0;
        do {
            disposable0 = (Disposable)this.upstream.get();
            if(disposable0 == this || disposable0 == DisposableHelper.DISPOSED) {
                return false;
            }
        }
        while(!this.upstream.compareAndSet(disposable0, DisposableHelper.DISPOSED));
        if(disposable0 != null) {
            disposable0.dispose();
        }
        this.countDown();
        return true;
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override
    public Object get() throws InterruptedException, ExecutionException {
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

    @Override  // io.reactivex.Observer
    public void onComplete() {
        if(this.value == null) {
            this.onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            Disposable disposable0 = (Disposable)this.upstream.get();
            if(disposable0 == this || disposable0 == DisposableHelper.DISPOSED) {
                return;
            }
        }
        while(!this.upstream.compareAndSet(disposable0, this));
        this.countDown();
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

