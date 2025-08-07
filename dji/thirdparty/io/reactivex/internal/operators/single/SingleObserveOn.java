package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleObserveOn extends Single {
    static final class ObserveOnSingleObserver extends AtomicReference implements SingleObserver, Disposable, Runnable {
        final SingleObserver actual;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Object value;

        ObserveOnSingleObserver(SingleObserver singleObserver0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override
        public void run() {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                this.actual.onError(throwable0);
                return;
            }
            this.actual.onSuccess(this.value);
        }
    }

    final Scheduler scheduler;
    final SingleSource source;

    public SingleObserveOn(SingleSource singleSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        ObserveOnSingleObserver singleObserveOn$ObserveOnSingleObserver0 = new ObserveOnSingleObserver(singleObserver0, this.scheduler);
        this.source.subscribe(singleObserveOn$ObserveOnSingleObserver0);
    }
}

