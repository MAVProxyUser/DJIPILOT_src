package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableObserveOn extends Completable {
    static final class ObserveOnCompletableObserver extends AtomicReference implements CompletableObserver, Disposable, Runnable {
        final CompletableObserver downstream;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        ObserveOnCompletableObserver(CompletableObserver completableObserver0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.Wwwwwwwwwwwwww(this));
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;
    final CompletableSource source;

    public CompletableObserveOn(CompletableSource completableSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

