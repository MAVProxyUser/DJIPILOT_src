package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class ObservableFromFuture extends Observable {
    final Future future;
    final long timeout;
    final TimeUnit unit;

    public ObservableFromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

