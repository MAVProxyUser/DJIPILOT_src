package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;

public final class ObservableJust extends Observable implements ScalarCallable {
    private final Object value;

    public ObservableJust(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
        return this.value;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

