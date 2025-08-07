package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

public final class FlowableAutoConnect extends Flowable {
    final AtomicInteger clients;
    final ConnectableFlowable njg;
    final Consumer njh;
    final int numberOfSubscribers;

    public FlowableAutoConnect(ConnectableFlowable connectableFlowable0, int v, Consumer consumer0) {
        this.njg = connectableFlowable0;
        this.numberOfSubscribers = v;
        this.njh = consumer0;
        this.clients = new AtomicInteger();
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

