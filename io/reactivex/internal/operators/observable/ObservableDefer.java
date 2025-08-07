package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import java.util.concurrent.Callable;

public final class ObservableDefer extends Observable {
    final Callable supplier;

    public ObservableDefer(Callable callable0) {
        this.supplier = callable0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

