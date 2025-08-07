package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeObserveOn extends AbstractMaybeWithUpstream {
    static final class ObserveOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final MaybeObserver actual;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Object value;

        ObserveOnMaybeObserver(MaybeObserver maybeObserver0, Scheduler scheduler0) {
            this.actual = maybeObserver0;
            this.scheduler = scheduler0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public MaybeObserveOn(MaybeSource maybeSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

