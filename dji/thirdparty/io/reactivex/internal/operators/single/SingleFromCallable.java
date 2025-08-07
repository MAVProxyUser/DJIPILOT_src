package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import java.util.concurrent.Callable;

public final class SingleFromCallable extends Single {
    final Callable callable;

    public SingleFromCallable(Callable callable0) {
        this.callable = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

