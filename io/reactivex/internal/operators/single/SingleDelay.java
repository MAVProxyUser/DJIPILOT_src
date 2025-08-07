package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

public final class SingleDelay extends Single {
    final class Delay implements SingleObserver {
        final class OnError implements Runnable {
            private final Throwable e;
            final Delay nnd;

            OnError(Throwable throwable0) {
                this.e = throwable0;
            }

            @Override
            public void run() {
            }
        }

        final class OnSuccess implements Runnable {
            final Delay nnd;
            private final Object value;

            OnSuccess(Delay singleDelay$Delay0, Object object0) {
            }

            @Override
            public void run() {
            }
        }

        final SingleObserver downstream;
        final SingleDelay nnc;
        private final SequentialDisposable sd;

        Delay(SingleDelay singleDelay0, SequentialDisposable sequentialDisposable0, SingleObserver singleObserver0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            OnSuccess singleDelay$Delay$OnSuccess0 = new OnSuccess(this, object0);
            Disposable disposable0 = this.nnc.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDelay$Delay$OnSuccess0, this.nnc.time, this.nnc.unit);
            this.sd.replace(disposable0);
        }
    }

    final boolean delayError;
    final Scheduler scheduler;
    final SingleSource source;
    final long time;
    final TimeUnit unit;

    public SingleDelay(SingleSource singleSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

