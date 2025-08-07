package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableAutoConnect extends Flowable {
    final AtomicInteger clients;
    final Consumer connection;
    final int numberOfSubscribers;
    final ConnectableFlowable source;

    public FlowableAutoConnect(ConnectableFlowable connectableFlowable0, int v, Consumer consumer0) {
        this.source = connectableFlowable0;
        this.numberOfSubscribers = v;
        this.connection = consumer0;
        this.clients = new AtomicInteger();
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

