package dji.thirdparty.io.reactivex.internal.observers;

public final class BlockingLastObserver extends BlockingBaseObserver {
    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
        this.value = null;
        this.error = throwable0;
        this.countDown();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }
}

