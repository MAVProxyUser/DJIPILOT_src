package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.fuseable.ScalarCallable;

public final class ObservableJust extends Observable implements ScalarCallable {
    private final Object value;

    public ObservableJust(Object object0) {
        this.value = object0;
    }

    @Override  // io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
        return this.value;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

