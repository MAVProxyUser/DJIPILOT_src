package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeDisposable extends AtomicReferenceArray implements Disposable {
    private static final long serialVersionUID;

    public ArrayCompositeDisposable(int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public Disposable replaceResource(int v, Disposable disposable0) {
    }

    public boolean setResource(int v, Disposable disposable0) {
    }
}

