package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ObjectPool implements SchedulerLifecycle {
    final int maxSize;
    final int minSize;
    Queue pool;
    private final AtomicReference schedulerWorker;
    private final long validationInterval;

    public ObjectPool() {
        this(0, 0, 67L);
    }

    private ObjectPool(int v, int v1, long v2) {
    }

    public Object borrowObject() {
        Object object0 = this.pool.poll();
        return object0 == null ? this.createObject() : object0;
    }

    protected abstract Object createObject();

    private void initialize(int v) {
    }

    public void returnObject(Object object0) {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void start() {
        Worker scheduler$Worker0 = Schedulers.computation().createWorker();
        if(this.schedulerWorker.compareAndSet(null, scheduler$Worker0)) {
            scheduler$Worker0.schedulePeriodically(new Action0() {
                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }, this.validationInterval, this.validationInterval, TimeUnit.SECONDS);
            return;
        }
        scheduler$Worker0.unsubscribe();
    }
}

