package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BasicIntQueueDisposable extends AtomicInteger implements QueueDisposable {
    private static final long serialVersionUID;

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }
}

