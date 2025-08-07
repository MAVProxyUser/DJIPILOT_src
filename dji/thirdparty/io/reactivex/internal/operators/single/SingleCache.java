package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCache extends Single implements SingleObserver {
    static final class CacheDisposable extends AtomicBoolean implements Disposable {
        final SingleObserver actual;
        final SingleCache parent;
        private static final long serialVersionUID;

        CacheDisposable(SingleObserver singleObserver0, SingleCache singleCache0) {
            this.actual = singleObserver0;
            this.parent = singleCache0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final CacheDisposable[] EMPTY;
    static final CacheDisposable[] TERMINATED;
    Throwable error;
    final AtomicReference observers;
    final SingleSource source;
    Object value;
    final AtomicInteger wip;

    static {
    }

    public SingleCache(SingleSource singleSource0) {
    }

    boolean add(CacheDisposable singleCache$CacheDisposable0) {
        do {
            CacheDisposable[] arr_singleCache$CacheDisposable = (CacheDisposable[])this.observers.get();
            if(arr_singleCache$CacheDisposable == SingleCache.TERMINATED) {
                return false;
            }
            CacheDisposable[] arr_singleCache$CacheDisposable1 = new CacheDisposable[arr_singleCache$CacheDisposable.length + 1];
            System.arraycopy(arr_singleCache$CacheDisposable, 0, arr_singleCache$CacheDisposable1, 0, arr_singleCache$CacheDisposable.length);
            arr_singleCache$CacheDisposable1[arr_singleCache$CacheDisposable.length] = singleCache$CacheDisposable0;
        }
        while(!this.observers.compareAndSet(arr_singleCache$CacheDisposable, arr_singleCache$CacheDisposable1));
        return true;
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }

    void remove(CacheDisposable singleCache$CacheDisposable0) {
        CacheDisposable[] arr_singleCache$CacheDisposable1;
        do {
            CacheDisposable[] arr_singleCache$CacheDisposable = (CacheDisposable[])this.observers.get();
            int v = arr_singleCache$CacheDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = -1;
            for(int v2 = 0; v2 < v; ++v2) {
                if(arr_singleCache$CacheDisposable[v2] == singleCache$CacheDisposable0) {
                    v1 = v2;
                    break;
                }
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_singleCache$CacheDisposable1 = SingleCache.EMPTY;
            }
            else {
                CacheDisposable[] arr_singleCache$CacheDisposable2 = new CacheDisposable[v - 1];
                System.arraycopy(arr_singleCache$CacheDisposable, 0, arr_singleCache$CacheDisposable2, 0, v1);
                System.arraycopy(arr_singleCache$CacheDisposable, v1 + 1, arr_singleCache$CacheDisposable2, v1, v - v1 - 1);
                arr_singleCache$CacheDisposable1 = arr_singleCache$CacheDisposable2;
            }
        }
        while(!this.observers.compareAndSet(arr_singleCache$CacheDisposable, arr_singleCache$CacheDisposable1));
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

