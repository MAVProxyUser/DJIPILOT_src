package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public abstract class SinglePostCompleteSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
    static final long COMPLETE_MASK;
    static final long REQUEST_MASK;
    protected final Subscriber downstream;
    protected long produced;
    private static final long serialVersionUID;
    protected Subscription upstream;
    protected Object value;

    public SinglePostCompleteSubscriber(Subscriber subscriber0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    protected final void complete(Object object0) {
    }

    protected void onDrop(Object object0) {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // org.reactivestreams.Subscription
    public final void request(long v) {
    }
}

