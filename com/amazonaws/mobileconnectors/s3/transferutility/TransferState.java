package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.logging.Log;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TransferState extends Enum {
    private static final TransferState[] $VALUES;
    public static final enum TransferState CANCELED;
    public static final enum TransferState COMPLETED;
    public static final enum TransferState FAILED;
    public static final enum TransferState IN_PROGRESS;
    private static final Log LOGGER;
    private static final Map MAP;
    public static final enum TransferState PART_COMPLETED;
    public static final enum TransferState PAUSED;
    public static final enum TransferState PENDING_CANCEL;
    public static final enum TransferState PENDING_NETWORK_DISCONNECT;
    public static final enum TransferState PENDING_PAUSE;
    public static final enum TransferState RESUMED_WAITING;
    public static final enum TransferState UNKNOWN;
    public static final enum TransferState WAITING;
    public static final enum TransferState WAITING_FOR_NETWORK;

    static {
    }

    private TransferState(String s, int v) {
    }

    public static TransferState getState(String s) {
    }

    public static TransferState valueOf(String s) {
    }

    public static TransferState[] values() {
        return (TransferState[])TransferState.$VALUES.clone();
    }
}

