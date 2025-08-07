package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleSubscribeOn extends Single {
    static final class SubscribeOnObserver extends AtomicReference implements SingleObserver, Disposable, Runnable {
        final SingleObserver downstream;
        private static final long serialVersionUID;
        final SingleSource source;
        final SequentialDisposable task;

        SubscribeOnObserver(SingleObserver singleObserver0, SingleSource singleSource0) {
            this.downstream = singleObserver0;
            this.source = singleSource0;
            this.task = new SequentialDisposable();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;
    final SingleSource source;

    public SingleSubscribeOn(SingleSource singleSource0, Scheduler scheduler0) {
        this.source = singleSource0;
        this.scheduler = scheduler0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

