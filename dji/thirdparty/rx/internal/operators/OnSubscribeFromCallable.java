package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.Callable;

public final class OnSubscribeFromCallable implements OnSubscribe {
    private final Callable resultFactory;

    public OnSubscribeFromCallable(Callable callable0) {
        this.resultFactory = callable0;
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

