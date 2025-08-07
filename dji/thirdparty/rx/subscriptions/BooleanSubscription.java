package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.atomic.AtomicReference;

public final class BooleanSubscription implements Subscription {
    static final Action0 EMPTY_ACTION;
    final AtomicReference actionRef;

    static {
    }

    public BooleanSubscription() {
    }

    private BooleanSubscription(Action0 action00) {
        this.actionRef = new AtomicReference(action00);
    }

    public static BooleanSubscription create() {
    }

    public static BooleanSubscription create(Action0 action00) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public final void unsubscribe() {
    }

    final class dji.thirdparty.rx.subscriptions.BooleanSubscription.1 implements Action0 {
        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }
    }

}

