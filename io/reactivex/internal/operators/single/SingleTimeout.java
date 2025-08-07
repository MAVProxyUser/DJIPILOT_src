package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTimeout extends Single {
    static final class TimeoutMainObserver extends AtomicReference implements SingleObserver, Disposable, Runnable {
        static final class TimeoutFallbackObserver extends AtomicReference implements SingleObserver {
            final SingleObserver downstream;
            private static final long serialVersionUID;

            TimeoutFallbackObserver(SingleObserver singleObserver0) {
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
        }

        final SingleObserver downstream;
        final TimeoutFallbackObserver fallback;
        SingleSource other;
        private static final long serialVersionUID;
        final AtomicReference task;
        final long timeout;
        final TimeUnit unit;

        TimeoutMainObserver(SingleObserver singleObserver0, SingleSource singleSource0, long v, TimeUnit timeUnit0) {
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
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
        }
    }

    final SingleSource other;
    final Scheduler scheduler;
    final SingleSource source;
    final long timeout;
    final TimeUnit unit;

    public SingleTimeout(SingleSource singleSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource1) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

