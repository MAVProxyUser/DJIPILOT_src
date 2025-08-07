package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

public abstract class BlockingBaseObserver extends CountDownLatch implements Observer, Disposable {
    volatile boolean cancelled;
    Throwable error;
    Disposable upstream;
    Object value;

    public final Object blockingGet() {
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
            return this.value;
        }
        throw ExceptionHelper.wrapOrThrow(throwable0);
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }
}

