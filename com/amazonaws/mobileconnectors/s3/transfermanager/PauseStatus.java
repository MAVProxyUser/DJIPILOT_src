package com.amazonaws.mobileconnectors.s3.transfermanager;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PauseStatus extends Enum {
    private static final PauseStatus[] $VALUES;
    public static final enum PauseStatus CANCELLED;
    public static final enum PauseStatus CANCELLED_BEFORE_START;
    public static final enum PauseStatus NOT_STARTED;
    public static final enum PauseStatus NO_EFFECT;
    public static final enum PauseStatus SUCCESS;

    static {
    }

    private PauseStatus(String s, int v) {
    }

    public boolean isCancelled() {
        return this == PauseStatus.CANCELLED || this == PauseStatus.CANCELLED_BEFORE_START;
    }

    public boolean isPaused() {
    }

    public boolean unchanged() {
    }

    public static PauseStatus valueOf(String s) {
    }

    public static PauseStatus[] values() {
    }
}

