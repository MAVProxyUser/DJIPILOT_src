package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;

public final class ParallelConcatMap extends ParallelFlowable {
    final ErrorMode errorMode;
    final Function mapper;
    final ParallelFlowable nmN;
    final int prefetch;

    public ParallelConcatMap(ParallelFlowable parallelFlowable0, Function function0, int v, ErrorMode errorMode0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

