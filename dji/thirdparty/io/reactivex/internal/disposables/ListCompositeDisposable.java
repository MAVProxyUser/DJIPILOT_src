package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.LinkedList;
import java.util.List;

public final class ListCompositeDisposable implements Disposable, DisposableContainer {
    volatile boolean disposed;
    List resources;

    public ListCompositeDisposable() {
    }

    public ListCompositeDisposable(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "resources is null");
        this.resources = new LinkedList();
        for(Object object0: iterable0) {
            ObjectHelper.requireNonNull(((Disposable)object0), "Disposable item is null");
            this.resources.add(((Disposable)object0));
        }
    }

    public ListCompositeDisposable(Disposable[] arr_disposable) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean add(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "d is null");
        if(!this.disposed) {
            synchronized(this) {
                if(!this.disposed) {
                    List list0 = this.resources;
                    if(list0 == null) {
                        list0 = new LinkedList();
                        this.resources = list0;
                    }
                    list0.add(disposable0);
                    return true;
                }
            }
        }
        disposable0.dispose();
        return false;
    }

    public boolean addAll(Disposable[] arr_disposable) {
    }

    public void clear() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean delete(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "Disposable item is null");
        if(this.disposed) {
            return false;
        }
        synchronized(this) {
            return this.disposed ? false : this.resources != null && (this.resources.remove(disposable0));
        }
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    void dispose(List list0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer
    public boolean remove(Disposable disposable0) {
    }
}

