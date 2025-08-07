package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCache extends Single implements SingleObserver {
    static final class CacheDisposable extends AtomicBoolean implements Disposable {
        final SingleObserver downstream;
        final SingleCache parent;
        private static final long serialVersionUID;

        CacheDisposable(SingleObserver singleObserver0, SingleCache singleCache0) {
            this.downstream = singleObserver0;
            this.parent = singleCache0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.compareAndSet(false, true)) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    Throwable error;
    static final CacheDisposable[] nmY;
    static final CacheDisposable[] nmZ;
    final AtomicReference observers;
    final SingleSource source;
    Object value;
    final AtomicInteger wip;

    static {
    }

    public SingleCache(SingleSource singleSource0) {
        this.source = singleSource0;
        this.wip = new AtomicInteger();
        this.observers = new AtomicReference(SingleCache.nmY);
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable singleCache$CacheDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable singleCache$CacheDisposable0) {
        do {
            CacheDisposable[] arr_singleCache$CacheDisposable = (CacheDisposable[])this.observers.get();
            if(arr_singleCache$CacheDisposable == SingleCache.nmZ) {
                return false;
            }
            CacheDisposable[] arr_singleCache$CacheDisposable1 = new CacheDisposable[arr_singleCache$CacheDisposable.length + 1];
            System.arraycopy(arr_singleCache$CacheDisposable, 0, arr_singleCache$CacheDisposable1, 0, arr_singleCache$CacheDisposable.length);
            arr_singleCache$CacheDisposable1[arr_singleCache$CacheDisposable.length] = singleCache$CacheDisposable0;
        }
        while(!this.observers.compareAndSet(arr_singleCache$CacheDisposable, arr_singleCache$CacheDisposable1));
        return true;
    }

    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

