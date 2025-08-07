package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BucketAccelerateStatus extends Enum {
    private static final BucketAccelerateStatus[] $VALUES;
    public static final enum BucketAccelerateStatus Enabled;
    public static final enum BucketAccelerateStatus Suspended;
    private final String accelerateStatus;

    static {
    }

    private BucketAccelerateStatus(String s, int v, String s1) {
        super(s, v);
        this.accelerateStatus = s1;
    }

    public static BucketAccelerateStatus fromValue(String s) throws IllegalArgumentException {
    }

    @Override
    public String toString() {
    }

    public static BucketAccelerateStatus valueOf(String s) {
    }

    public static BucketAccelerateStatus[] values() {
    }
}

