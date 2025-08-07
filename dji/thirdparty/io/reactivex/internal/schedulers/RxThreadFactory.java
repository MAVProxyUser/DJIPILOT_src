package dji.thirdparty.io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    final String prefix;
    final int priority;
    private static final long serialVersionUID;

    public RxThreadFactory(String s) {
    }

    public RxThreadFactory(String s, int v) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
    }

    @Override
    public String toString() {
    }
}

