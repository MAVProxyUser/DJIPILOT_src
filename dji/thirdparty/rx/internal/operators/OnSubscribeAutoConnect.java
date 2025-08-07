package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

public final class OnSubscribeAutoConnect implements OnSubscribe {
    final AtomicInteger clients;
    final Action1 connection;
    final int numberOfSubscribers;
    final ConnectableObservable source;

    public OnSubscribeAutoConnect(ConnectableObservable connectableObservable0, int v, Action1 action10) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

