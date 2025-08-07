package org.greenrobot.eventbus;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ThreadMode extends Enum {
    private static final ThreadMode[] $VALUES;
    public static final enum ThreadMode ASYNC;
    public static final enum ThreadMode BACKGROUND;
    public static final enum ThreadMode MAIN;
    public static final enum ThreadMode POSTING;

    static {
    }

    private ThreadMode(String s, int v) {
    }

    public static ThreadMode valueOf(String s) {
    }

    public static ThreadMode[] values() {
    }
}

