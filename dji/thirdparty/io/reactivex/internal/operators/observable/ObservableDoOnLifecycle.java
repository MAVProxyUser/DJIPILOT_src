package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;

public final class ObservableDoOnLifecycle extends AbstractObservableWithUpstream {
    private final Action onDispose;
    private final Consumer onSubscribe;

    public ObservableDoOnLifecycle(Observable observable0, Consumer consumer0, Action action0) {
        super(observable0);
        this.onSubscribe = consumer0;
        this.onDispose = action0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

