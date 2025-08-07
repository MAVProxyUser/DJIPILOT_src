package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class MaybeFromFuture extends Maybe {
    final Future future;
    final long timeout;
    final TimeUnit unit;

    public MaybeFromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        Object object0;
        Disposable disposable0 = Disposables.eiw();
        maybeObserver0.onSubscribe(disposable0);
        if(!disposable0.isDisposed()) {
            try {
                object0 = this.timeout > 0L ? this.future.get(this.timeout, this.unit) : this.future.get();
            }
            catch(Throwable throwable0) {
                if((throwable0 instanceof ExecutionException)) {
                    throwable0 = throwable0.getCause();
                }
                Exceptions.throwIfFatal(throwable0);
                if(!disposable0.isDisposed()) {
                    maybeObserver0.onError(throwable0);
                    return;
                }
                return;
            }
            if(!disposable0.isDisposed()) {
                if(object0 == null) {
                    maybeObserver0.onComplete();
                    return;
                }
                maybeObserver0.onSuccess(object0);
                return;
            }
        }
    }
}

