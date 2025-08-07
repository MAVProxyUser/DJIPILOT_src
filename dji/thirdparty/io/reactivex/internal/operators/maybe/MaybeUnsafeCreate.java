package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;

public final class MaybeUnsafeCreate extends AbstractMaybeWithUpstream {
    public MaybeUnsafeCreate(MaybeSource maybeSource0) {
        super(maybeSource0);
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

