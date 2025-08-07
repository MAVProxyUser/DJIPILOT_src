package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;

public abstract class BasicQueueDisposable implements QueueDisposable {
    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }
}

