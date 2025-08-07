package dji.thirdparty.rx.observables;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.internal.operators.OnSubscribeRefCount;

public abstract class ConnectableObservable extends Observable {
    protected ConnectableObservable(OnSubscribe observable$OnSubscribe0) {
    }

    public Observable autoConnect() {
    }

    public Observable autoConnect(int v) {
    }

    public Observable autoConnect(int v, Action1 action10) {
    }

    public final Subscription connect() {

        class dji.thirdparty.rx.observables.ConnectableObservable.1 implements Action1 {
            final Subscription[] val$out;

            dji.thirdparty.rx.observables.ConnectableObservable.1(ConnectableObservable connectableObservable0, Subscription[] arr_subscription) {
            }

            public void call(Subscription subscription0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public abstract void connect(Action1 arg1);

    public Observable refCount() {
        return ConnectableObservable.create(new OnSubscribeRefCount(this));
    }
}

