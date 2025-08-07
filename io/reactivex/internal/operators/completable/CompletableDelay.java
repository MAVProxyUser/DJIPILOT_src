package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableDelay extends Completable {
    static final class Delay extends AtomicReference implements CompletableObserver, Disposable, Runnable {
        final long delay;
        final boolean delayError;
        final CompletableObserver downstream;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;

        Delay(CompletableObserver completableObserver0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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

        @Override
        public void run() {
            Throwable throwable0 = this.error;
            this.error = null;
            if(throwable0 != null) {
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onComplete();
        }
    }

    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final CompletableSource source;
    final TimeUnit unit;

    public CompletableDelay(CompletableSource completableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

