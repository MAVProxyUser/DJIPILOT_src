package dji.thirdparty.rx.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;

public final class OperatorIfThen implements OnSubscribe {
    final Func0 condition;
    final Observable orElse;
    final Observable then;

    public OperatorIfThen(Func0 func00, Observable observable0, Observable observable1) {
        this.condition = func00;
        this.then = observable0;
        this.orElse = observable1;
    }

    public void call(Subscriber subscriber0) {
        Observable observable0;
        try {
            observable0 = ((Boolean)this.condition.call()).booleanValue() ? this.then : this.orElse;
        }
        catch(Throwable throwable0) {
            subscriber0.onError(throwable0);
            return;
        }
        observable0.subscribe(subscriber0);
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

