package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

final class FutureDisposable extends AtomicReference implements Disposable {
    private final boolean allowInterrupt;
    private static final long serialVersionUID;

    FutureDisposable(Future future0, boolean z) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        Future future0 = (Future)this.get();
        return future0 == null || (future0.isDone());
    }
}

