package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.FlowableOperator;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableLift extends AbstractFlowableWithUpstream {
    final FlowableOperator operator;

    public FlowableLift(Publisher publisher0, FlowableOperator flowableOperator0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

