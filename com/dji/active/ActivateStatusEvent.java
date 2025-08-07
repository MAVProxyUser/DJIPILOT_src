package com.dji.active;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActivateStatusEvent extends Enum {
    public static final enum ActivateStatusEvent Actived;
    public static final enum ActivateStatusEvent GetFail;
    public static final enum ActivateStatusEvent UnActive;
    public static final enum ActivateStatusEvent Unknown;
    private static final ActivateStatusEvent[] bFZ;

    static {
    }

    private ActivateStatusEvent(String s, int v) {
    }

    public static ActivateStatusEvent valueOf(String s) {
    }

    public static ActivateStatusEvent[] values() {
    }
}

