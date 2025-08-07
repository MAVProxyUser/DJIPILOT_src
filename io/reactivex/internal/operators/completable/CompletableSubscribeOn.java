package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableSubscribeOn extends Completable {
    static final class SubscribeOnObserver extends AtomicReference implements CompletableObserver, Disposable, Runnable {
        final CompletableObserver downstream;
        private static final long serialVersionUID;
        final CompletableSource source;
        final SequentialDisposable task;

        SubscribeOnObserver(CompletableObserver completableObserver0, CompletableSource completableSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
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

    public CompletableSubscribeOn(CompletableSource completableSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        SubscribeOnObserver completableSubscribeOn$SubscribeOnObserver0 = new SubscribeOnObserver(completableObserver0, this.source);
        completableObserver0.onSubscribe(completableSubscribeOn$SubscribeOnObserver0);
        Disposable disposable0 = this.scheduler.Wwwwwwwwwwwwww(completableSubscribeOn$SubscribeOnObserver0);
        completableSubscribeOn$SubscribeOnObserver0.task.replace(disposable0);
    }
}

