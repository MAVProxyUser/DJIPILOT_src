package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FullArbiter extends FullArbiterPad2 implements Subscription {
    static final Subscription INITIAL;
    static final Object REQUEST;
    final Subscriber actual;
    volatile boolean cancelled;
    final SpscLinkedArrayQueue queue;
    long requested;
    Disposable resource;
    volatile Subscription s;

    static {
    }

    public FullArbiter(Subscriber subscriber0, Disposable disposable0, int v) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    void dispose() {
    }

    void drain() {
    }

    public void onComplete(Subscription subscription0) {
        this.queue.offer(subscription0, NotificationLite.complete());
        this.drain();
    }

    public void onError(Throwable throwable0, Subscription subscription0) {
    }

    public boolean onNext(Object object0, Subscription subscription0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    public boolean setSubscription(Subscription subscription0) {
        if(this.cancelled) {
            if(subscription0 != null) {
                subscription0.cancel();
            }
            return false;
        }
        ObjectHelper.requireNonNull(subscription0, "s is null");
        Subscription subscription1 = this.s;
        Object object0 = NotificationLite.subscription(subscription0);
        this.queue.offer(subscription1, object0);
        this.drain();
        return true;
    }

    final class dji.thirdparty.io.reactivex.internal.subscriptions.FullArbiter.1 implements Subscription {
        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

}

