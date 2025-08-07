package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;

public final class BooleanSubscription extends AtomicBoolean implements Subscription {
    private static final long serialVersionUID;

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    public boolean isCancelled() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    @Override
    public String toString() {
    }
}

