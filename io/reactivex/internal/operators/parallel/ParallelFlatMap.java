package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;

public final class ParallelFlatMap extends ParallelFlowable {
    final boolean delayError;
    final Function mapper;
    final int maxConcurrency;
    final ParallelFlowable nmN;
    final int prefetch;

    public ParallelFlatMap(ParallelFlowable parallelFlowable0, Function function0, boolean z, int v, int v1) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

