package com.dji.industry.pilot.domain.event;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LiveVideoEvent extends Enum {
    public static final enum LiveVideoEvent CommandHide;
    public static final enum LiveVideoEvent CommandOffline;
    public static final enum LiveVideoEvent CommandOnline;
    public static final enum LiveVideoEvent CommandShow;
    public static final enum LiveVideoEvent CommandStart;
    public static final enum LiveVideoEvent CommandStartCheck;
    public static final enum LiveVideoEvent CommandStop;
    public static final enum LiveVideoEvent CommandStopCheck;
    private static final LiveVideoEvent[] djK;

    static {
    }

    private LiveVideoEvent(String s, int v) {
    }

    public static LiveVideoEvent valueOf(String s) {
    }

    public static LiveVideoEvent[] values() {
    }
}

