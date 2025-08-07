package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;

public class OperatorDoOnSubscribe implements Operator {
    private final Action0 subscribe;

    public OperatorDoOnSubscribe(Action0 action00) {
        this.subscribe = action00;
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

