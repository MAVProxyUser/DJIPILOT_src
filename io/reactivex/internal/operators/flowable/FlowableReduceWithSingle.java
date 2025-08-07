package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.BiFunction;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

public final class FlowableReduceWithSingle extends Single {
    final BiFunction reducer;
    final Callable seedSupplier;
    final Publisher source;

    public FlowableReduceWithSingle(Publisher publisher0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

