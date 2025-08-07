package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import java.util.concurrent.Callable;

public final class ObservableFromCallable extends Observable implements Callable {
    final Callable callable;

    public ObservableFromCallable(Callable callable0) {
    }

    @Override
    public Object call() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

