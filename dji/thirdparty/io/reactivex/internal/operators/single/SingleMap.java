package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;

public final class SingleMap extends Single {
    final Function mapper;
    final SingleSource source;

    public SingleMap(SingleSource singleSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.single.SingleMap.1 implements SingleObserver {
            final SingleObserver val$t;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleMap.1(SingleMap singleMap0, SingleObserver singleObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                this.val$t.onSubscribe(disposable0);
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
                Object object1;
                try {
                    object1 = SingleMap.this.mapper.apply(object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.onError(throwable0);
                    return;
                }
                this.val$t.onSuccess(object1);
            }
        }

    }
}

