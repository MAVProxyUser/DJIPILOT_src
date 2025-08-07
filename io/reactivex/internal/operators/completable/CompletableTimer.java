package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableTimer extends Completable {
    static final class TimerDisposable extends AtomicReference implements Disposable, Runnable {
        final CompletableObserver downstream;
        private static final long serialVersionUID;

        TimerDisposable(CompletableObserver completableObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
            this.downstream.onComplete();
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public CompletableTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

