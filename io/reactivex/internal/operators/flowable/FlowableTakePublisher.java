package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

public final class FlowableTakePublisher extends Flowable {
    final long limit;
    final Publisher source;

    public FlowableTakePublisher(Publisher publisher0, long v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        TakeSubscriber flowableTake$TakeSubscriber0 = new TakeSubscriber(subscriber0, this.limit);
        this.source.subscribe(flowableTake$TakeSubscriber0);
    }
}

