package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;

public final class SingleDoOnSuccess extends Single {
    final Consumer onSuccess;
    final SingleSource source;

    public SingleDoOnSuccess(SingleSource singleSource0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        dji.thirdparty.io.reactivex.internal.operators.single.SingleDoOnSuccess.1 singleDoOnSuccess$10 = new SingleObserver(singleObserver0) {
            final SingleObserver val$s;

            {
                SingleDoOnSuccess.this = singleDoOnSuccess0;
                this.val$s = singleObserver0;
                super();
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
        };
        this.source.subscribe(singleDoOnSuccess$10);
    }
}

