package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableCache extends Completable implements CompletableObserver {
    final class InnerCompletableCache extends AtomicBoolean implements Disposable {
        final CompletableObserver downstream;
        private static final long serialVersionUID;

        InnerCompletableCache(CompletableCache completableCache0, CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get();
        }
    }

    Throwable error;
    static final InnerCompletableCache[] niC;
    static final InnerCompletableCache[] niD;
    final AtomicReference observers;
    final AtomicBoolean once;
    final CompletableSource source;

    static {
    }

    public CompletableCache(CompletableSource completableSource0) {
        this.source = completableSource0;
        this.observers = new AtomicReference(CompletableCache.niC);
        this.once = new AtomicBoolean();
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCompletableCache completableCache$InnerCompletableCache0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCompletableCache completableCache$InnerCompletableCache0) {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
    }
}

