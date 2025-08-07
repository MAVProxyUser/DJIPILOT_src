package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class OnSubscribeDelaySubscriptionOther implements OnSubscribe {
    final Observable main;
    final Observable other;

    public OnSubscribeDelaySubscriptionOther(Observable observable0, Observable observable1) {
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscriptionOther.1 extends Subscriber {
            boolean done;
            final Subscriber val$child;
            final SerialSubscription val$serial;

            dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscriptionOther.1(Subscriber subscriber0, SerialSubscription serialSubscription0) {
                OnSubscribeDelaySubscriptionOther.this = onSubscribeDelaySubscriptionOther0;
                this.val$child = subscriber0;
                this.val$serial = serialSubscription0;
                super();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.onCompleted();
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

