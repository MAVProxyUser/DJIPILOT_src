package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithSingle extends AbstractObservableWithUpstream {
    static final class ConcatWithObserver extends AtomicReference implements Observer, SingleObserver, Disposable {
        final Observer downstream;
        boolean inSingle;
        SingleSource other;
        private static final long serialVersionUID;

        ConcatWithObserver(Observer observer0, SingleSource singleSource0) {
            this.downstream = observer0;
            this.other = singleSource0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer, io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer, io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            if((DisposableHelper.setOnce(this, disposable0)) && !this.inSingle) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource other;

    public ObservableConcatWithSingle(Observable observable0, SingleSource singleSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

