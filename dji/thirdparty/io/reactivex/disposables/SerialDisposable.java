package dji.thirdparty.io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;

public final class SerialDisposable implements Disposable {
    final AtomicReference resource;

    public SerialDisposable() {
    }

    public SerialDisposable(Disposable disposable0) {
        this.resource = new AtomicReference(disposable0);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public Disposable get() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public boolean replace(Disposable disposable0) {
    }

    public boolean set(Disposable disposable0) {
    }
}

