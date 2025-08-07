package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;

public final class SingleHide extends Single {
    static final class HideSingleObserver implements SingleObserver, Disposable {
        final SingleObserver downstream;
        Disposable upstream;

        HideSingleObserver(SingleObserver singleObserver0) {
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
    }

    final SingleSource source;

    public SingleHide(SingleSource singleSource0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        HideSingleObserver singleHide$HideSingleObserver0 = new HideSingleObserver(singleObserver0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleHide$HideSingleObserver0);
    }
}

