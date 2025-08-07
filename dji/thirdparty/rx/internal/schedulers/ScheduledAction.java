package dji.thirdparty.rx.internal.schedulers;

import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.util.SubscriptionList;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ScheduledAction extends AtomicReference implements Subscription, Runnable {
    final class FutureCompleter implements Subscription {
        private final Future f;

        FutureCompleter(ScheduledAction scheduledAction0, Future future0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class Remover2 extends AtomicBoolean implements Subscription {
        final SubscriptionList parent;
        final ScheduledAction s;
        private static final long serialVersionUID;

        public Remover2(ScheduledAction scheduledAction0, SubscriptionList subscriptionList0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            if(this.compareAndSet(false, true)) {
                this.parent.remove(this.s);
            }
        }
    }

    static final class Remover extends AtomicBoolean implements Subscription {
        final CompositeSubscription parent;
        final ScheduledAction s;
        private static final long serialVersionUID;

        public Remover(ScheduledAction scheduledAction0, CompositeSubscription compositeSubscription0) {
            this.s = scheduledAction0;
            this.parent = compositeSubscription0;
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            if(this.compareAndSet(false, true)) {
                this.parent.remove(this.s);
            }
        }
    }

    final Action0 action;
    final SubscriptionList cancel;
    private static final long serialVersionUID;

    public ScheduledAction(Action0 action00) {
    }

    public ScheduledAction(Action0 action00, SubscriptionList subscriptionList0) {
    }

    public ScheduledAction(Action0 action00, CompositeSubscription compositeSubscription0) {
        this.action = action00;
        this.cancel = new SubscriptionList(new Remover(this, compositeSubscription0));
    }

    public void add(Subscription subscription0) {
    }

    public void add(Future future0) {
    }

    public void addParent(SubscriptionList subscriptionList0) {
    }

    public void addParent(CompositeSubscription compositeSubscription0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    @Override
    public void run() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
        if(!this.cancel.isUnsubscribed()) {
            this.cancel.unsubscribe();
        }
    }
}

