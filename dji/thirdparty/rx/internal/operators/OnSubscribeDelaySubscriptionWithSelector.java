package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func0;

public final class OnSubscribeDelaySubscriptionWithSelector implements OnSubscribe {
    final Observable source;
    final Func0 subscriptionDelay;

    public OnSubscribeDelaySubscriptionWithSelector(Observable observable0, Func0 func00) {
    }

    public void call(Subscriber subscriber0) {
        try {
            ((Observable)this.subscriptionDelay.call()).take(1).unsafeSubscribe(new Subscriber(subscriber0) {
                final Subscriber val$child;

                {
                    OnSubscribeDelaySubscriptionWithSelector.this = onSubscribeDelaySubscriptionWithSelector0;
                    this.val$child = subscriber0;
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
                }
            });
        }
        catch(Throwable throwable0) {
            Exceptions.throwOrReport(throwable0, subscriber0);
        }
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

