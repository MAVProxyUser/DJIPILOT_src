package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ScalarCallable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;

public final class FlowableEmpty extends Flowable implements ScalarCallable {
    public static final Flowable njE;

    static {
        FlowableEmpty.njE = new FlowableEmpty();
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        EmptySubscription.complete(subscriber0);
    }

    @Override  // io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
        return null;
    }
}

