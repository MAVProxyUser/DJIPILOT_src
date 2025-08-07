package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class CompletableFromSingle extends Completable {
    static final class CompletableFromSingleObserver implements SingleObserver {
        final CompletableObserver co;

        CompletableFromSingleObserver(CompletableObserver completableObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.co.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            this.co.onSubscribe(disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource single;

    public CompletableFromSingle(SingleSource singleSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

