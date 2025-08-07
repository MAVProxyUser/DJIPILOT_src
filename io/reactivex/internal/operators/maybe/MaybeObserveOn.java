package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeObserveOn extends AbstractMaybeWithUpstream {
    static final class ObserveOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final MaybeObserver downstream;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Object value;

        ObserveOnMaybeObserver(MaybeObserver maybeObserver0, Scheduler scheduler0) {
            this.downstream = maybeObserver0;
            this.scheduler = scheduler0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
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
            this.value = object0;
            DisposableHelper.replace(this, this.scheduler.Wwwwwwwwwwwwww(this));
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public MaybeObserveOn(MaybeSource maybeSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObserveOnMaybeObserver(maybeObserver0, this.scheduler));
    }
}

