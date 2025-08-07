package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTimer extends Single {
    static final class TimerDisposable extends AtomicReference implements Disposable, Runnable {
        final SingleObserver downstream;
        private static final long serialVersionUID;

        TimerDisposable(SingleObserver singleObserver0) {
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
            this.downstream.onSuccess(Long.valueOf(0L));
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public SingleTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

