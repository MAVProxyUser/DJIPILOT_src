package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiConsumer;

public final class SingleDoOnEvent extends Single {
    final BiConsumer onEvent;
    final SingleSource source;

    public SingleDoOnEvent(SingleSource singleSource0, BiConsumer biConsumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.single.SingleDoOnEvent.1 implements SingleObserver {
            final SingleObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleDoOnEvent.1(SingleDoOnEvent singleDoOnEvent0, SingleObserver singleObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
                try {
                    SingleDoOnEvent.this.onEvent.accept(null, throwable0);
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                }
                this.val$s.onError(throwable0);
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

