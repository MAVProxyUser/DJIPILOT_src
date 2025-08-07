package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCache extends Maybe implements MaybeObserver {
    static final class CacheDisposable extends AtomicReference implements Disposable {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        CacheDisposable(MaybeObserver maybeObserver0, MaybeCache maybeCache0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == null;
        }
    }

    static final CacheDisposable[] EMPTY;
    static final CacheDisposable[] TERMINATED;
    Throwable error;
    final AtomicReference observers;
    final AtomicReference source;
    Object value;

    static {
    }

    public MaybeCache(MaybeSource maybeSource0) {
    }

    boolean add(CacheDisposable maybeCache$CacheDisposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        CacheDisposable[] arr_maybeCache$CacheDisposable = (CacheDisposable[])this.observers.getAndSet(MaybeCache.TERMINATED);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.actual.onError(throwable0);
            }
        }
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public void onSuccess(Object object0) {
    }

    void remove(CacheDisposable maybeCache$CacheDisposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        CacheDisposable maybeCache$CacheDisposable0 = new CacheDisposable(maybeObserver0, this);
        maybeObserver0.onSubscribe(maybeCache$CacheDisposable0);
        if(this.add(maybeCache$CacheDisposable0)) {
            if(maybeCache$CacheDisposable0.isDisposed()) {
                this.remove(maybeCache$CacheDisposable0);
                return;
            }
            MaybeSource maybeSource0 = (MaybeSource)this.source.getAndSet(null);
            if(maybeSource0 != null) {
                maybeSource0.subscribe(this);
            }
            return;
        }
        if(!maybeCache$CacheDisposable0.isDisposed()) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                maybeObserver0.onError(throwable0);
                return;
            }
            Object object0 = this.value;
            if(object0 != null) {
                maybeObserver0.onSuccess(object0);
                return;
            }
            maybeObserver0.onComplete();
        }
    }
}

