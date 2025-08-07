package com.lmax.disruptor.util;

import java.util.concurrent.ThreadFactory;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DaemonThreadFactory extends Enum implements ThreadFactory {
    private static final DaemonThreadFactory[] $VALUES;
    public static final enum DaemonThreadFactory INSTANCE;

    static {
    }

    private DaemonThreadFactory(String s, int v) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
    }

    public static DaemonThreadFactory valueOf(String s) {
    }

    public static DaemonThreadFactory[] values() {
    }
}

