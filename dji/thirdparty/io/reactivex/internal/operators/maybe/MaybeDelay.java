package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelay extends AbstractMaybeWithUpstream {
    static final class DelayMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final MaybeObserver actual;
        final long delay;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;
        Object value;

        DelayMaybeObserver(MaybeObserver maybeObserver0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                this.actual.onError(throwable0);
                return;
            }
            Object object0 = this.value;
            if(object0 != null) {
                this.actual.onSuccess(object0);
                return;
            }
            this.actual.onComplete();
        }

        void schedule() {
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public MaybeDelay(MaybeSource maybeSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

