package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import java.util.concurrent.atomic.AtomicLong;

public abstract class BasicQueueSubscription extends AtomicLong implements QueueSubscription {
    private static final long serialVersionUID;

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }
}

