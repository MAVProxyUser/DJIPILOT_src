package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.fuseable.ScalarCallable;

public final class ObservableEmpty extends Observable implements ScalarCallable {
    public static final Observable nlR;

    static {
    }

    @Override  // io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

