package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class FutureObserver extends CountDownLatch implements Observer, Disposable, Future {
    Throwable error;
    final AtomicReference s;
    Object value;

    @Override
    public boolean cancel(boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override
    public Object get() throws InterruptedException, ExecutionException {
        if(this.getCount() != 0L) {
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

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override
    public boolean isDone() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

