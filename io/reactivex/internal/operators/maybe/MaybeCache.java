package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCache extends Maybe implements MaybeObserver {
    static final class CacheDisposable extends AtomicReference implements Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        CacheDisposable(MaybeObserver maybeObserver0, MaybeCache maybeCache0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            MaybeCache maybeCache0 = (MaybeCache)this.getAndSet(null);
            if(maybeCache0 != null) {
                maybeCache0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    Throwable error;
    static final CacheDisposable[] nkK;
    static final CacheDisposable[] nkL;
    final AtomicReference observers;
    final AtomicReference source;
    Object value;

    static {
        MaybeCache.nkK = new CacheDisposable[0];
        MaybeCache.nkL = new CacheDisposable[0];
    }

    public MaybeCache(MaybeSource maybeSource0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        CacheDisposable maybeCache$CacheDisposable0 = new CacheDisposable(maybeObserver0, this);
        maybeObserver0.onSubscribe(maybeCache$CacheDisposable0);
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeCache$CacheDisposable0)) {
            if(maybeCache$CacheDisposable0.isDisposed()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeCache$CacheDisposable0);
                return;
            }
            MaybeSource maybeSource0 = (MaybeSource)this.source.getAndSet(null);
            if(maybeSource0 != null) {
                maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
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

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable maybeCache$CacheDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable maybeCache$CacheDisposable0) {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onComplete() {
        CacheDisposable[] arr_maybeCache$CacheDisposable = (CacheDisposable[])this.observers.getAndSet(MaybeCache.nkL);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.downstream.onComplete();
            }
        }
    }

    @Override  // io.reactivex.MaybeObserver
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        CacheDisposable[] arr_maybeCache$CacheDisposable = (CacheDisposable[])this.observers.getAndSet(MaybeCache.nkL);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.downstream.onError(throwable0);
            }
        }
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSuccess(Object object0) {
    }
}

