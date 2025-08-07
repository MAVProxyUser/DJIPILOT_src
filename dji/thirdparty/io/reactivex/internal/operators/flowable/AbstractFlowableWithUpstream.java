package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher;
import dji.thirdparty.org.reactivestreams.Publisher;

abstract class AbstractFlowableWithUpstream extends Flowable implements HasUpstreamPublisher {
    protected final Publisher source;

    AbstractFlowableWithUpstream(Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher
    public final Publisher source() {
    }
}

