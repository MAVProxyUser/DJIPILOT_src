package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableObserveOn extends Completable {
    static final class ObserveOnCompletableObserver extends AtomicReference implements CompletableObserver, Disposable, Runnable {
        final CompletableObserver actual;
        Throwable error;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        ObserveOnCompletableObserver(CompletableObserver completableObserver0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                this.error = null;
                this.actual.onError(throwable0);
                return;
            }
            this.actual.onComplete();
        }
    }

    final Scheduler scheduler;
    final CompletableSource source;

    public CompletableObserveOn(CompletableSource completableSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        ObserveOnCompletableObserver completableObserveOn$ObserveOnCompletableObserver0 = new ObserveOnCompletableObserver(completableObserver0, this.scheduler);
        this.source.subscribe(completableObserveOn$ObserveOnCompletableObserver0);
    }
}

