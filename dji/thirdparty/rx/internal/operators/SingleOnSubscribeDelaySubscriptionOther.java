package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class SingleOnSubscribeDelaySubscriptionOther implements OnSubscribe {
    final Single main;
    final Observable other;

    public SingleOnSubscribeDelaySubscriptionOther(Single single0, Observable observable0) {
    }

    public void call(SingleSubscriber singleSubscriber0) {

        class dji.thirdparty.rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.1 extends SingleSubscriber {
            final SingleSubscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.1(SingleOnSubscribeDelaySubscriptionOther singleOnSubscribeDelaySubscriptionOther0, SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onSuccess(Object object0) {
            }
        }


        class dji.thirdparty.rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.2 extends Subscriber {
            boolean done;
            final SingleSubscriber val$child;
            final SerialSubscription val$serial;

            dji.thirdparty.rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.2(SingleSubscriber singleSubscriber0, SerialSubscription serialSubscription0) {
                SingleOnSubscribeDelaySubscriptionOther.this = singleOnSubscribeDelaySubscriptionOther0;
                this.val$child = singleSubscriber0;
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
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

