package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableMergeArray extends Completable {
    static final class InnerCompletableObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver downstream;
        final AtomicBoolean once;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        InnerCompletableObserver(CompletableObserver completableObserver0, AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, int v) {
            this.downstream = completableObserver0;
            this.once = atomicBoolean0;
            this.set = compositeDisposable0;
            this.lazySet(v);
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

    final CompletableSource[] sources;

    public CompletableMergeArray(CompletableSource[] arr_completableSource) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

