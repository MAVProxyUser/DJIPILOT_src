package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithCompletable extends AbstractObservableWithUpstream {
    static final class ConcatWithObserver extends AtomicReference implements CompletableObserver, Observer, Disposable {
        final Observer downstream;
        boolean inCompletable;
        CompletableSource other;
        private static final long serialVersionUID;

        ConcatWithObserver(Observer observer0, CompletableSource completableSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.CompletableObserver, io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource other;

    public ObservableConcatWithCompletable(Observable observable0, CompletableSource completableSource0) {
        super(observable0);
        this.other = completableSource0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new ConcatWithObserver(observer0, this.other));
    }
}

