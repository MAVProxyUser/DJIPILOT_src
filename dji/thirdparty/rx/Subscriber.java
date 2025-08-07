package dji.thirdparty.rx;

import dji.thirdparty.rx.internal.util.SubscriptionList;

public abstract class Subscriber implements Observer, Subscription {
    private static final Long NOT_SET;
    private Producer producer;
    private long requested;
    private final Subscriber subscriber;
    private final SubscriptionList subscriptions;

    static {
    }

    protected Subscriber() {
    }

    protected Subscriber(Subscriber subscriber0) {
    }

    protected Subscriber(Subscriber subscriber0, boolean z) {
    }

    public final void add(Subscription subscription0) {
    }

    private void addToRequested(long v) {
        if(this.requested == ((long)Subscriber.NOT_SET)) {
            this.requested = v;
            return;
        }
        long v1 = this.requested + v;
        if(v1 < 0L) {
            this.requested = 0x7FFFFFFFFFFFFFFFL;
            return;
        }
        this.requested = v1;
    }

    @Override  // dji.thirdparty.rx.Subscription
    public final boolean isUnsubscribed() {
    }

    public void onStart() {
    }

    public final void request(long v) {
    }

    public void setProducer(Producer producer0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public final void unsubscribe() {
        this.subscriptions.unsubscribe();
    }
}

