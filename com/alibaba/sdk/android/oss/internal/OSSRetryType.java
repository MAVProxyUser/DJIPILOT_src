package com.alibaba.sdk.android.oss.internal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OSSRetryType extends Enum {
    public static final enum OSSRetryType OSSRetryTypeShouldFixedTimeSkewedAndRetry;
    public static final enum OSSRetryType OSSRetryTypeShouldNotRetry;
    public static final enum OSSRetryType OSSRetryTypeShouldRetry;
    private static final OSSRetryType[] box;

    static {
    }

    private OSSRetryType(String s, int v) {
    }

    public static OSSRetryType valueOf(String s) {
    }

    public static OSSRetryType[] values() {
    }
}

