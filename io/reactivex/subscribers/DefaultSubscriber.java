package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import org.reactivestreams.Subscription;

public abstract class DefaultSubscriber implements FlowableSubscriber {
    Subscription upstream;

    protected final void cancel() {
    }

    protected void onStart() {
        this.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // io.reactivex.FlowableSubscriber
    public final void onSubscribe(Subscription subscription0) {
    }

    protected final void request(long v) {
    }
}

