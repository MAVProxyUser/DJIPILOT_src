package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;

public final class SingleFromUnsafeSource extends Single {
    final SingleSource source;

    public SingleFromUnsafeSource(SingleSource singleSource0) {
        this.source = singleSource0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

