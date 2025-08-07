package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeDisposable extends AtomicReferenceArray implements Disposable {
    private static final long serialVersionUID;

    public ArrayCompositeDisposable(int v) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public Disposable replaceResource(int v, Disposable disposable0) {
        Disposable disposable1;
        do {
            disposable1 = (Disposable)this.get(v);
            if(disposable1 == DisposableHelper.DISPOSED) {
                disposable0.dispose();
                return null;
            }
        }
        while(!this.compareAndSet(v, disposable1, disposable0));
        return disposable1;
    }

    public boolean setResource(int v, Disposable disposable0) {
        Disposable disposable1;
        do {
            disposable1 = (Disposable)this.get(v);
            if(disposable1 == DisposableHelper.DISPOSED) {
                disposable0.dispose();
                return false;
            }
        }
        while(!this.compareAndSet(v, disposable1, disposable0));
        if(disposable1 != null) {
            disposable1.dispose();
        }
        return true;
    }
}

