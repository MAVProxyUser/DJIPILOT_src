package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class BlockingMultiObserver extends CountDownLatch implements CompletableObserver, MaybeObserver, SingleObserver {
    volatile boolean cancelled;
    Throwable error;
    Disposable upstream;
    Object value;

    public boolean blockingAwait(long v, TimeUnit timeUnit0) {
    }

    public Object blockingGet() {
    }

    public Object blockingGet(Object object0) {
        if(this.getCount() != 0L) {
            try {
                BlockingHelper.ejB();
                this.await();
            }
            catch(InterruptedException interruptedException0) {
                this.dispose();
                throw ExceptionHelper.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.error;
        if(throwable0 == null) {
            return this.value == null ? object0 : this.value;
        }
        throw ExceptionHelper.wrapOrThrow(throwable0);
    }

    public Throwable blockingGetError() {
        if(this.getCount() != 0L) {
            try {
                BlockingHelper.ejB();
                this.await();
                return this.error;
            }
            catch(InterruptedException throwable0) {
                this.dispose();
                return throwable0;
            }
        }
        return this.error;
    }

    public Throwable blockingGetError(long v, TimeUnit timeUnit0) {
    }

    void dispose() {
        this.cancelled = true;
        Disposable disposable0 = this.upstream;
        if(disposable0 != null) {
            disposable0.dispose();
        }
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
        this.upstream = disposable0;
        if(this.cancelled) {
            disposable0.dispose();
        }
    }

    @Override  // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
        this.value = object0;
        this.countDown();
    }
}

