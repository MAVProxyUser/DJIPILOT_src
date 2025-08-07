package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Producer;
import java.util.concurrent.atomic.AtomicLong;

public final class BackpressureDrainManager extends AtomicLong implements Producer {
    public interface BackpressureQueueCallback {
        boolean accept(Object arg1);

        void complete(Throwable arg1);

        Object peek();

        Object poll();
    }

    protected final BackpressureQueueCallback actual;
    protected boolean emitting;
    protected Throwable exception;
    protected volatile boolean terminated;

    public BackpressureDrainManager(BackpressureQueueCallback backpressureDrainManager$BackpressureQueueCallback0) {
    }

    public final void drain() {
    }

    public final boolean isTerminated() {
    }

    @Override  // dji.thirdparty.rx.Producer
    public final void request(long v) {
    }

    public final void terminate() {
    }

    public final void terminate(Throwable throwable0) {
    }

    public final void terminateAndDrain() {
    }

    public final void terminateAndDrain(Throwable throwable0) {
    }
}

