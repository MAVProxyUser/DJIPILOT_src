package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

final class DisposeOnCancel implements Future {
    final Disposable d;

    DisposeOnCancel(Disposable disposable0) {
    }

    @Override
    public boolean cancel(boolean z) {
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

    @Override
    public boolean isDone() {
    }
}

