package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableAutoConnect extends Observable {
    final AtomicInteger clients;
    final Consumer njh;
    final ConnectableObservable nlz;
    final int numberOfObservers;

    public ObservableAutoConnect(ConnectableObservable connectableObservable0, int v, Consumer consumer0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

