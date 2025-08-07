package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import org.reactivestreams.Publisher;

abstract class AbstractFlowableWithUpstream extends Flowable implements HasUpstreamPublisher {
    protected final Flowable nja;

    AbstractFlowableWithUpstream(Flowable flowable0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamPublisher
    public final Publisher eiN() {
    }
}

