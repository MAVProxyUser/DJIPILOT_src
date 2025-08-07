package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;

public final class OnSubscribeDefer implements OnSubscribe {
    final Func0 observableFactory;

    public OnSubscribeDefer(Func0 func00) {
        this.observableFactory = func00;
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

