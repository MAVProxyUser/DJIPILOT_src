package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimer extends Maybe {
    static final class TimerDisposable extends AtomicReference implements Disposable, Runnable {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        TimerDisposable(MaybeObserver maybeObserver0) {
            this.actual = maybeObserver0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }

        void setFuture(Disposable disposable0) {
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public MaybeTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

