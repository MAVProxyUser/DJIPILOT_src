package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class SubscriptionArbiter extends AtomicInteger implements Subscription {
    Subscription actual;
    volatile boolean cancelled;
    final AtomicLong missedProduced;
    final AtomicLong missedRequested;
    final AtomicReference missedSubscription;
    long requested;
    private static final long serialVersionUID;
    protected boolean unbounded;

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    final void drain() {
    }

    final void drainLoop() {
        Subscription subscription0 = null;
        long v = 0L;
        int v1 = 1;
        do {
            Subscription subscription1 = (Subscription)this.missedSubscription.get();
            if(subscription1 != null) {
                subscription1 = (Subscription)this.missedSubscription.getAndSet(null);
            }
            long v2 = this.missedRequested.get();
            if(v2 != 0L) {
                v2 = this.missedRequested.getAndSet(0L);
            }
            long v3 = this.missedProduced.get();
            if(v3 != 0L) {
                v3 = this.missedProduced.getAndSet(0L);
            }
            Subscription subscription2 = this.actual;
            if(this.cancelled) {
                if(subscription2 != null) {
                    subscription2.cancel();
                    this.actual = null;
                }
                if(subscription1 != null) {
                    subscription1.cancel();
                }
            }
            else {
                long v4 = this.requested;
                if(v4 != 0x7FFFFFFFFFFFFFFFL) {
                    v4 = BackpressureHelper.addCap(v4, v2);
                    if(v4 != 0x7FFFFFFFFFFFFFFFL) {
                        long v5 = v4 - v3;
                        if(v5 < 0L) {
                            SubscriptionHelper.reportMoreProduced(v5);
                            v5 = 0L;
                        }
                        v4 = v5;
                    }
                    this.requested = v4;
                }
                if(subscription1 != null) {
                    if(subscription2 != null) {
                        subscription2.cancel();
                    }
                    this.actual = subscription1;
                    if(v4 != 0L) {
                        v = BackpressureHelper.addCap(v, v4);
                        subscription0 = subscription1;
                    }
                }
                else if(subscription2 != null && v2 != 0L) {
                    v = BackpressureHelper.addCap(v, v2);
                    subscription0 = subscription2;
                }
            }
            v1 = this.addAndGet(-v1);
        }
        while(v1 != 0);
        if(v != 0L) {
            subscription0.request(v);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
    }

    public final void produced(long v) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public final void request(long v) {
    }

    public final void setSubscription(Subscription subscription0) {
    }
}

