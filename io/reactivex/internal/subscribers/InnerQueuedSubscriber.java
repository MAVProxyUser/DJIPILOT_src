package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class InnerQueuedSubscriber extends AtomicReference implements FlowableSubscriber, Subscription {
    volatile boolean done;
    int fusionMode;
    final int limit;
    final InnerQueuedSubscriberSupport parent;
    final int prefetch;
    long produced;
    volatile SimpleQueue queue;
    private static final long serialVersionUID;

    public InnerQueuedSubscriber(InnerQueuedSubscriberSupport innerQueuedSubscriberSupport0, int v) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    public boolean isDone() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
        this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
        if(SubscriptionHelper.setOnce(this, subscription0)) {
            if((subscription0 instanceof QueueSubscription)) {
                int v = ((QueueSubscription)subscription0).requestFusion(3);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (QueueSubscription)subscription0;
                    this.done = true;
                    this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (QueueSubscription)subscription0;
                    QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscription0, this.prefetch);
                    return;
                }
            }
            this.queue = QueueDrainHelper.Wp(this.prefetch);
            QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscription0, this.prefetch);
        }
    }

    public SimpleQueue queue() {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    public void requestOne() {
    }

    public void setDone() {
    }
}

