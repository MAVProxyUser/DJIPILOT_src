package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatIterable extends Completable {
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver downstream;
        final SequentialDisposable sd;
        private static final long serialVersionUID;
        final Iterator sources;

        ConcatInnerObserver(CompletableObserver completableObserver0, Iterator iterator0) {
        }

        void next() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
            this.next();
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Iterable sources;

    public CompletableConcatIterable(Iterable iterable0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

