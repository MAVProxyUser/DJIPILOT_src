package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;

public final class SingleContains extends Single {
    final BiPredicate comparer;
    final SingleSource source;
    final Object value;

    public SingleContains(SingleSource singleSource0, Object object0, BiPredicate biPredicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.single.SingleContains.1 implements SingleObserver {
            final SingleObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleContains.1(SingleContains singleContains0, SingleObserver singleObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }
}

