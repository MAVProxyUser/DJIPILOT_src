package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableDoFinally extends Completable {
    static final class DoFinallyObserver extends AtomicInteger implements CompletableObserver, Disposable {
        final CompletableObserver downstream;
        final Action onFinally;
        private static final long serialVersionUID;
        Disposable upstream;

        DoFinallyObserver(CompletableObserver completableObserver0, Action action0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void eiP() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

    final Action onFinally;
    final CompletableSource source;

    public CompletableDoFinally(CompletableSource completableSource0, Action action0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

