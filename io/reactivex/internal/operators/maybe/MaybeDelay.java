package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelay extends AbstractMaybeWithUpstream {
    static final class DelayMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final long delay;
        final MaybeObserver downstream;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;
        Object value;

        DelayMaybeObserver(MaybeObserver maybeObserver0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                this.downstream.onError(throwable0);
                return;
            }
            Object object0 = this.value;
            if(object0 != null) {
                this.downstream.onSuccess(object0);
                return;
            }
            this.downstream.onComplete();
        }

        void schedule() {
        }
    }

    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public MaybeDelay(MaybeSource maybeSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

