package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OnSubscribeDelaySubscription implements OnSubscribe {
    final Scheduler scheduler;
    final Observable source;
    final long time;
    final TimeUnit unit;

    public OnSubscribeDelaySubscription(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscription.1 implements Action0 {
            final Subscriber val$s;

            dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscription.1(OnSubscribeDelaySubscription onSubscribeDelaySubscription0, Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

