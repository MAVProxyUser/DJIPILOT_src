package org.greenrobot.eventbus;

final class Subscription {
    volatile boolean active;
    final Object subscriber;
    final SubscriberMethod subscriberMethod;

    Subscription(Object object0, SubscriberMethod subscriberMethod0) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Subscription)) && this.subscriber == ((Subscription)object0).subscriber && (this.subscriberMethod.equals(((Subscription)object0).subscriberMethod));
    }

    @Override
    public int hashCode() {
        return this.subscriber.hashCode() + this.subscriberMethod.methodString.hashCode();
    }
}

