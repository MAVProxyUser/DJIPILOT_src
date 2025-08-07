package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.disposables.Disposables;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class MaybeFromFuture extends Maybe {
    final Future future;
    final long timeout;
    final TimeUnit unit;

    public MaybeFromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        Object object0;
        Disposable disposable0 = Disposables.empty();
        maybeObserver0.onSubscribe(disposable0);
        if(!disposable0.isDisposed()) {
            try {
                object0 = this.timeout > 0L ? this.future.get(this.timeout, this.unit) : this.future.get();
            }
            catch(InterruptedException interruptedException0) {
                if(!disposable0.isDisposed()) {
                    maybeObserver0.onError(interruptedException0);
                    return;
                }
                return;
            }
            catch(ExecutionException executionException0) {
                if(!disposable0.isDisposed()) {
                    maybeObserver0.onError(executionException0.getCause());
                }
                return;
            }
            catch(TimeoutException timeoutException0) {
                if(!disposable0.isDisposed()) {
                    maybeObserver0.onError(timeoutException0);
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

