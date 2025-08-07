package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceMaybeObserver implements MaybeObserver, Disposable {
    private final ListCompositeDisposable resources;
    private final AtomicReference s;

    public final void add(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(((Disposable)this.s.get()));
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable0) {
        boolean z = !DisposableHelper.setOnce(this.s, disposable0);
    }
}

