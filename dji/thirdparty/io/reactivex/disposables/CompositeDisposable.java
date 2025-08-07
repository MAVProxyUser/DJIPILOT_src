package dji.thirdparty.io.reactivex.disposables;

import dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.util.OpenHashSet;

public final class CompositeDisposable implements Disposable, DisposableContainer {
    volatile boolean disposed;
    OpenHashSet resources;

    public CompositeDisposable() {
    }

    public CompositeDisposable(Iterable iterable0) {
    }

    public CompositeDisposable(Disposable[] arr_disposable) {
        ObjectHelper.requireNonNull(arr_disposable, "resources is null");
        this.resources = new OpenHashSet(arr_disposable.length + 1);
        for(int v = 0; v < arr_disposable.length; ++v) {
            Disposable disposable0 = arr_disposable[v];
            ObjectHelper.requireNonNull(disposable0, "Disposable item is null");
            this.resources.add(disposable0);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean add(Disposable disposable0) {
    }

    public boolean addAll(Disposable[] arr_disposable) {
    }

    public void clear() {
        OpenHashSet openHashSet0;
        if(this.disposed) {
            return;
        }
        synchronized(this) {
            if(this.disposed) {
                return;
            }
            openHashSet0 = this.resources;
            this.resources = null;
        }
        this.dispose(openHashSet0);
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean delete(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    void dispose(OpenHashSet openHashSet0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean remove(Disposable disposable0) {
    }

    public int size() {
    }
}

