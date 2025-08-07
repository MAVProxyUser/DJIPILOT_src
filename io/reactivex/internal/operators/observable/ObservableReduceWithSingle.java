package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.BiFunction;
import java.util.concurrent.Callable;

public final class ObservableReduceWithSingle extends Single {
    final BiFunction reducer;
    final Callable seedSupplier;
    final ObservableSource source;

    public ObservableReduceWithSingle(ObservableSource observableSource0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

