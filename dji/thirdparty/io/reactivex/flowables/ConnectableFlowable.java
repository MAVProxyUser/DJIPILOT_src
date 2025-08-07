package dji.thirdparty.io.reactivex.flowables;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;

public abstract class ConnectableFlowable extends Flowable {
    public Flowable autoConnect() {
        return this.autoConnect(1);
    }

    public Flowable autoConnect(int v) {
    }

    public Flowable autoConnect(int v, Consumer consumer0) {
    }

    public final Disposable connect() {
    }

    public abstract void connect(Consumer arg1);

    public Flowable refCount() {
    }
}

