package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.observers.DisposableLambdaObserver;

public final class ObservableDoOnLifecycle extends AbstractObservableWithUpstream {
    private final Action niB;
    private final Consumer onSubscribe;

    public ObservableDoOnLifecycle(Observable observable0, Consumer consumer0, Action action0) {
        super(observable0);
        this.onSubscribe = consumer0;
        this.niB = action0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new DisposableLambdaObserver(observer0, this.onSubscribe, this.niB));
    }
}

