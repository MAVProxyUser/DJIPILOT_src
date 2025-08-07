package dji.thirdparty.io.reactivex.observables;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.functions.Functions;

public abstract class ConnectableObservable extends Observable {
    public Observable autoConnect() {
    }

    public Observable autoConnect(int v) {
        return this.autoConnect(v, Functions.emptyConsumer());
    }

    public Observable autoConnect(int v, Consumer consumer0) {
    }

    public final Disposable connect() {
    }

    public abstract void connect(Consumer arg1);

    public Observable refCount() {
    }
}

