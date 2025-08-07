package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableMergeWithCompletable extends AbstractObservableWithUpstream {
    static final class MergeWithObserver extends AtomicInteger implements Observer, Disposable {
        static final class OtherObserver extends AtomicReference implements CompletableObserver {
            final MergeWithObserver parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithObserver observableMergeWithCompletable$MergeWithObserver0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final Observer downstream;
        final AtomicThrowable error;
        final AtomicReference mainDisposable;
        volatile boolean mainDone;
        volatile boolean otherDone;
        final OtherObserver otherObserver;
        private static final long serialVersionUID;

        MergeWithObserver(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.mainDone = true;
            if(this.otherDone) {
                HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, this, this.error);
            }
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            DisposableHelper.dispose(this.mainDisposable);
            HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, throwable0, this, this.error);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
        }
    }

    final CompletableSource other;

    public ObservableMergeWithCompletable(Observable observable0, CompletableSource completableSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

