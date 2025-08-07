package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.Subscriber;

public class OnSubscribeSingle implements OnSubscribe {
    private final Observable observable;

    public OnSubscribeSingle(Observable observable0) {
    }

    public void call(SingleSubscriber singleSubscriber0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeSingle.1 extends Subscriber {
            private Object emission;
            private boolean emittedTooMany;
            private boolean itemEmitted;
            final SingleSubscriber val$child;

            dji.thirdparty.rx.internal.operators.OnSubscribeSingle.1(OnSubscribeSingle onSubscribeSingle0, SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                if(this.itemEmitted) {
                    this.emittedTooMany = true;
                    IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("Observable emitted too many elements");
                    this.val$child.onError(illegalArgumentException0);
                    this.unsubscribe();
                    return;
                }
                this.itemEmitted = true;
                this.emission = object0;
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    public static OnSubscribeSingle create(Observable observable0) {
    }
}

