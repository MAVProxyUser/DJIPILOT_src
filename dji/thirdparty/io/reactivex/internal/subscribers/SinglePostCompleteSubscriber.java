package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;

public abstract class SinglePostCompleteSubscriber extends AtomicLong implements Subscriber, Subscription {
    static final long COMPLETE_MASK;
    static final long REQUEST_MASK;
    protected final Subscriber actual;
    protected long produced;
    protected Subscription s;
    private static final long serialVersionUID;
    protected Object value;

    public SinglePostCompleteSubscriber(Subscriber subscriber0) {
        this.actual = subscriber0;
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    protected final void complete(Object object0) {
    }

    protected void onDrop(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
        if(SubscriptionHelper.validate(this.s, subscription0)) {
            this.s = subscription0;
            this.actual.onSubscribe(this);
        }
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public final void request(long v) {
    }
}

