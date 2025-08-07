package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;

public final class CompletableOnErrorComplete extends Completable {
    final class OnError implements CompletableObserver {
        private final CompletableObserver downstream;
        final CompletableOnErrorComplete niR;

        OnError(CompletableOnErrorComplete completableOnErrorComplete0, CompletableObserver completableObserver0) {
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

    final Predicate predicate;
    final CompletableSource source;

    public CompletableOnErrorComplete(CompletableSource completableSource0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

