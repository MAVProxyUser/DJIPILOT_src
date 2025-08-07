package io.reactivex.internal.observers;

public final class BlockingLastObserver extends BlockingBaseObserver {
    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
        this.value = object0;
    }
}

