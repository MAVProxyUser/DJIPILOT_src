package dji.thirdparty.rx.internal.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    final String prefix;

    public RxThreadFactory(String s) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
    }
}

