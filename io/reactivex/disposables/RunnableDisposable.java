package io.reactivex.disposables;

final class RunnableDisposable extends ReferenceDisposable {
    private static final long serialVersionUID;

    RunnableDisposable(Runnable runnable0) {
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    protected void onDisposed(Object object0) {
    }

    protected void onDisposed(Runnable runnable0) {
    }

    @Override
    public String toString() {
    }
}

