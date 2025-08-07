package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class ObservableFromFuture extends Observable {
    final Future future;
    final long timeout;
    final TimeUnit unit;

    public ObservableFromFuture(Future future0, long v, TimeUnit timeUnit0) {
        this.future = future0;
        this.timeout = v;
        this.unit = timeUnit0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

