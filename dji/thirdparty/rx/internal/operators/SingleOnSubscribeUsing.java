package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;

public final class SingleOnSubscribeUsing implements OnSubscribe {
    final Action1 disposeAction;
    final boolean disposeEagerly;
    final Func0 resourceFactory;
    final Func1 singleFactory;

    public SingleOnSubscribeUsing(Func0 func00, Func1 func10, Action1 action10, boolean z) {
    }

    public void call(SingleSubscriber singleSubscriber0) {

        class dji.thirdparty.rx.internal.operators.SingleOnSubscribeUsing.1 extends SingleSubscriber {
            final SingleSubscriber val$child;
            final Object val$resource;

            dji.thirdparty.rx.internal.operators.SingleOnSubscribeUsing.1(SingleOnSubscribeUsing singleOnSubscribeUsing0, Object object0, SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    void handleSubscriptionTimeError(SingleSubscriber singleSubscriber0, Object object0, Throwable throwable0) {
    }
}

