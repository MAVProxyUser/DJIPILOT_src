package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableAutoConnect extends Observable {
    final AtomicInteger clients;
    final Consumer connection;
    final int numberOfObservers;
    final ConnectableObservable source;

    public ObservableAutoConnect(ConnectableObservable connectableObservable0, int v, Consumer consumer0) {
        this.source = connectableObservable0;
        this.numberOfObservers = v;
        this.connection = consumer0;
        this.clients = new AtomicInteger();
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(observer0);
        if(this.clients.incrementAndGet() == this.numberOfObservers) {
            this.source.connect(this.connection);
        }
    }
}

