package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;

public final class SingleOnErrorReturn extends Single {
    final SingleSource source;
    final Object value;
    final Function valueSupplier;

    public SingleOnErrorReturn(SingleSource singleSource0, Function function0, Object object0) {
        this.source = singleSource0;
        this.valueSupplier = function0;
        this.value = object0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.single.SingleOnErrorReturn.1 implements SingleObserver {
            final SingleObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleOnErrorReturn.1(SingleOnErrorReturn singleOnErrorReturn0, SingleObserver singleObserver0) {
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

