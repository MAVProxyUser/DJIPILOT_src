package dji.thirdparty.rx.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import java.util.Map;

public final class OperatorSwitchCase implements OnSubscribe {
    final Func0 caseSelector;
    final Observable defaultCase;
    final Map mapOfCases;

    public OperatorSwitchCase(Func0 func00, Map map0, Observable observable0) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

