package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscription;

public abstract class BasicFuseableConditionalSubscriber implements ConditionalSubscriber, QueueSubscription {
    protected final ConditionalSubscriber actual;
    protected boolean done;
    protected QueueSubscription qs;
    protected Subscription s;
    protected int sourceMode;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0) {
    }

    protected void afterDownstream() {
    }

    protected boolean beforeDownstream() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    protected final void fail(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
        this.s.request(v);
    }

    protected final int transitiveBoundaryFusion(int v) {
    }
}

