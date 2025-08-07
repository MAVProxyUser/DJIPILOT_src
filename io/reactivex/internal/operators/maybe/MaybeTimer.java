package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimer extends Maybe {
    static final class TimerDisposable extends AtomicReference implements Disposable, Runnable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        TimerDisposable(MaybeObserver maybeObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override
        public void run() {
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public MaybeTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        TimerDisposable maybeTimer$TimerDisposable0 = new TimerDisposable(maybeObserver0);
        maybeObserver0.onSubscribe(maybeTimer$TimerDisposable0);
        maybeTimer$TimerDisposable0.Wwwwwwwwwwwwwwwwwww(this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeTimer$TimerDisposable0, this.delay, this.unit));
    }
}

