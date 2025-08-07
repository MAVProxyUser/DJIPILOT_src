package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceObserver implements Observer, Disposable {
    private final ListCompositeDisposable resources;
    private final AtomicReference s;

    public final void add(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }
}

