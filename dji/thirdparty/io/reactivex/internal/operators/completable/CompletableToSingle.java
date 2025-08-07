package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;

public final class CompletableToSingle extends Single {
    final Object completionValue;
    final Callable completionValueSupplier;
    final CompletableSource source;

    public CompletableToSingle(CompletableSource completableSource0, Callable callable0, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableToSingle.1 implements CompletableObserver {
            final SingleObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableToSingle.1(CompletableToSingle completableToSingle0, SingleObserver singleObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }
}

