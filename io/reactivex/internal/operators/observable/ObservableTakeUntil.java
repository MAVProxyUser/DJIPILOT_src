package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTakeUntil extends AbstractObservableWithUpstream {
    static final class TakeUntilMainObserver extends AtomicInteger implements Observer, Disposable {
        final class OtherObserver extends AtomicReference implements Observer {
            private static final long serialVersionUID;

            OtherObserver(TakeUntilMainObserver observableTakeUntil$TakeUntilMainObserver0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
                TakeUntilMainObserver.this.otherError(throwable0);
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final Observer downstream;
        final AtomicThrowable error;
        final OtherObserver otherObserver;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        TakeUntilMainObserver(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.upstream.get()));
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this.upstream, disposable0);
        }

        void otherComplete() {
            DisposableHelper.dispose(this.upstream);
            HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, this, this.error);
        }

        void otherError(Throwable throwable0) {
        }
    }

    final ObservableSource other;

    public ObservableTakeUntil(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        TakeUntilMainObserver observableTakeUntil$TakeUntilMainObserver0 = new TakeUntilMainObserver(observer0);
        observer0.onSubscribe(observableTakeUntil$TakeUntilMainObserver0);
        this.other.subscribe(observableTakeUntil$TakeUntilMainObserver0.otherObserver);
        this.source.subscribe(observableTakeUntil$TakeUntilMainObserver0);
    }
}

