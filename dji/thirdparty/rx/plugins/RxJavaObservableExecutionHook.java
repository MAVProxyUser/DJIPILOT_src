package dji.thirdparty.rx.plugins;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscription;

public abstract class RxJavaObservableExecutionHook {
    public OnSubscribe onCreate(OnSubscribe observable$OnSubscribe0) {
    }

    public Operator onLift(Operator observable$Operator0) {
    }

    public Throwable onSubscribeError(Throwable throwable0) {
    }

    public Subscription onSubscribeReturn(Subscription subscription0) {
    }

    public OnSubscribe onSubscribeStart(Observable observable0, OnSubscribe observable$OnSubscribe0) {
    }
}

