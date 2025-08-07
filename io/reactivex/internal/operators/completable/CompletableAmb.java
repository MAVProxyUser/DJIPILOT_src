package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableAmb extends Completable {
    static final class Amb implements CompletableObserver {
        private final CompletableObserver downstream;
        private final AtomicBoolean once;
        private final CompositeDisposable set;

        Amb(AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
            this.set.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    private final CompletableSource[] sources;
    private final Iterable sourcesIterable;

    public CompletableAmb(CompletableSource[] arr_completableSource, Iterable iterable0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

