package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;

public final class ObservableFromUnsafeSource extends Observable {
    final ObservableSource source;

    public ObservableFromUnsafeSource(ObservableSource observableSource0) {
        this.source = observableSource0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

