package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObserver extends AtomicReference implements Observer, Disposable {
    public static final Object TERMINATED;
    final Queue queue;
    private static final long serialVersionUID;

    static {
    }

    public BlockingObserver(Queue queue0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        if(DisposableHelper.dispose(this)) {
            this.queue.offer(BlockingObserver.TERMINATED);
        }
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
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

