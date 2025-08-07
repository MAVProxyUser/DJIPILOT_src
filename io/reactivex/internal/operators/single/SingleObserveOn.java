package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleObserveOn extends Single {
    static final class ObserveOnSingleObserver extends AtomicReference implements SingleObserver, Disposable, Runnable {
        final SingleObserver downstream;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Object value;

        ObserveOnSingleObserver(SingleObserver singleObserver0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;
    final SingleSource source;

    public SingleObserveOn(SingleSource singleSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

