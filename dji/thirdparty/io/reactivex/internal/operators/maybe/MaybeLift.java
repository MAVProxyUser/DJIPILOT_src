package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeOperator;
import dji.thirdparty.io.reactivex.MaybeSource;

public final class MaybeLift extends AbstractMaybeWithUpstream {
    final MaybeOperator operator;

    public MaybeLift(MaybeSource maybeSource0, MaybeOperator maybeOperator0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

