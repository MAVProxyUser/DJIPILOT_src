package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatArray extends Completable {
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver downstream;
        int index;
        final SequentialDisposable sd;
        private static final long serialVersionUID;
        final CompletableSource[] sources;

        ConcatInnerObserver(CompletableObserver completableObserver0, CompletableSource[] arr_completableSource) {
            this.downstream = completableObserver0;
            this.sources = arr_completableSource;
            this.sd = new SequentialDisposable();
        }

        void next() {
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

    public CompletableConcatArray(CompletableSource[] arr_completableSource) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

