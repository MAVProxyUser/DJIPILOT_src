package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleOperator;
import dji.thirdparty.io.reactivex.SingleSource;

public final class SingleLift extends Single {
    final SingleOperator onLift;
    final SingleSource source;

    public SingleLift(SingleSource singleSource0, SingleOperator singleOperator0) {
        this.source = singleSource0;
        this.onLift = singleOperator0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

