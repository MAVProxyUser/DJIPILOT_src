package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleUnsubscribeOn extends Single {
    static final class UnsubscribeOnSingleObserver extends AtomicReference implements SingleObserver, Disposable, Runnable {
        final SingleObserver downstream;
        Disposable ds;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        UnsubscribeOnSingleObserver(SingleObserver singleObserver0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.setOnce(this, disposable0)) {
                this.downstream.onSubscribe(this);
            }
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

    public SingleUnsubscribeOn(SingleSource singleSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

