package dji.thirdparty.rx.plugins;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.Subscription;

public abstract class RxJavaSingleExecutionHook {
    public OnSubscribe onCreate(OnSubscribe single$OnSubscribe0) {
    }

    public Operator onLift(Operator observable$Operator0) {
    }

    public Throwable onSubscribeError(Throwable throwable0) {
    }

    public Subscription onSubscribeReturn(Subscription subscription0) {
    }

    public dji.thirdparty.rx.Observable.OnSubscribe onSubscribeStart(Single single0, dji.thirdparty.rx.Observable.OnSubscribe observable$OnSubscribe0) {
    }
}

