package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

public final class SingleToObservable extends Observable {
    static final class SingleToObservableObserver extends DeferredScalarDisposable implements SingleObserver {
        private static final long serialVersionUID;
        Disposable upstream;

        SingleToObservableObserver(Observer observer0) {
        }

        @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            this.complete(object0);
        }
    }

    final SingleSource source;

    public SingleToObservable(SingleSource singleSource0) {
    }

    public static SingleObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

