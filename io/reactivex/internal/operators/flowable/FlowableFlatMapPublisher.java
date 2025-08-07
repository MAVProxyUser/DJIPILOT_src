package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

public final class FlowableFlatMapPublisher extends Flowable {
    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;
    final Publisher source;

    public FlowableFlatMapPublisher(Publisher publisher0, Function function0, boolean z, int v, int v1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

