package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class SingleHide extends Single {
    static final class HideSingleObserver implements SingleObserver, Disposable {
        final SingleObserver actual;
        Disposable d;

        HideSingleObserver(SingleObserver singleObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource source;

    public SingleHide(SingleSource singleSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        HideSingleObserver singleHide$HideSingleObserver0 = new HideSingleObserver(singleObserver0);
        this.source.subscribe(singleHide$HideSingleObserver0);
    }
}

