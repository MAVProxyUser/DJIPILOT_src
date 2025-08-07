package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

abstract class AbstractMaybeWithUpstream extends Maybe implements HasUpstreamMaybeSource {
    protected final MaybeSource source;

    AbstractMaybeWithUpstream(MaybeSource maybeSource0) {
        this.source = maybeSource0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public final MaybeSource source() {
    }
}

