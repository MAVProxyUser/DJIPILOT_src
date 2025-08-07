package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

public final class FlowableConcatMapEagerPublisher extends Flowable {
    final ErrorMode errorMode;
    final Function mapper;
    final int maxConcurrency;
    final int prefetch;
    final Publisher source;

    public FlowableConcatMapEagerPublisher(Publisher publisher0, Function function0, int v, int v1, ErrorMode errorMode0) {
        this.source = publisher0;
        this.mapper = function0;
        this.maxConcurrency = v;
        this.prefetch = v1;
        this.errorMode = errorMode0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        ConcatMapEagerDelayErrorSubscriber flowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber0 = new ConcatMapEagerDelayErrorSubscriber(subscriber0, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode);
        this.source.subscribe(flowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber0);
    }
}

