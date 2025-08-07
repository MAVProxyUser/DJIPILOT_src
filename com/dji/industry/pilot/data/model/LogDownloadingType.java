package com.dji.industry.pilot.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LogDownloadingType extends Enum {
    public static final enum LogDownloadingType DOWNLOADING_TYPE_BOTH;
    public static final enum LogDownloadingType DOWNLOADING_TYPE_NO_RC;
    public static final enum LogDownloadingType DOWNLOADING_TYPE_ONLY_RC;
    public static final enum LogDownloadingType UNKNOWN;
    private static final LogDownloadingType[] cLZ;
    int mValue;

    static {
    }

    private LogDownloadingType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public int value() {
    }

    public static LogDownloadingType valueOf(String s) {
    }

    public static LogDownloadingType[] values() {
    }
}

