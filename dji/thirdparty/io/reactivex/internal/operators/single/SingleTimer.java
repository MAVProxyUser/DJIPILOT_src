package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTimer extends Single {
    static final class TimerDisposable extends AtomicReference implements Disposable, Runnable {
        final SingleObserver actual;
        private static final long serialVersionUID;

        TimerDisposable(SingleObserver singleObserver0) {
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

    public SingleTimer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

