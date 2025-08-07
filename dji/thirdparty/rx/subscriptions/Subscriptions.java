package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.Future;

public final class Subscriptions {
    static final class FutureSubscription implements Subscription {
        final Future f;

        public FutureSubscription(Future future0) {
            this.f = future0;
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class Unsubscribed implements Subscription {
        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    private static final Unsubscribed UNSUBSCRIBED;

    static {
    }

    public static Subscription create(Action0 action00) {
        return BooleanSubscription.create(action00);
    }

    public static Subscription empty() {
    }

    public static Subscription from(Future future0) {
    }

    public static CompositeSubscription from(Subscription[] arr_subscription) {
    }

    public static Subscription unsubscribed() {
    }
}

