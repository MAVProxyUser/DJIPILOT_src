package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposables;

public final class SingleJust extends Single {
    final Object value;

    public SingleJust(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        singleObserver0.onSubscribe(Disposables.disposed());
        singleObserver0.onSuccess(this.value);
    }
}

