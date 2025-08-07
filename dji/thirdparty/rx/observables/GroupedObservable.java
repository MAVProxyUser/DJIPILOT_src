package dji.thirdparty.rx.observables;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;

public class GroupedObservable extends Observable {
    private final Object key;

    protected GroupedObservable(Object object0, OnSubscribe observable$OnSubscribe0) {
    }

    public static GroupedObservable create(Object object0, OnSubscribe observable$OnSubscribe0) {
    }

    public static GroupedObservable from(Object object0, Observable observable0) {
        return new GroupedObservable(object0, new OnSubscribe(observable0) {
            final Observable val$o;

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    public Object getKey() {
    }
}

