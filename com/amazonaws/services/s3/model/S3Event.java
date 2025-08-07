package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class S3Event extends Enum {
    private static final S3Event[] $VALUES;
    public static final enum S3Event ObjectCreated;
    public static final enum S3Event ObjectCreatedByCompleteMultipartUpload;
    public static final enum S3Event ObjectCreatedByCopy;
    public static final enum S3Event ObjectCreatedByPost;
    public static final enum S3Event ObjectCreatedByPut;
    public static final enum S3Event ObjectRemoved;
    public static final enum S3Event ObjectRemovedDelete;
    public static final enum S3Event ObjectRemovedDeleteMarkerCreated;
    public static final enum S3Event ReducedRedundancyLostObject;
    private final String event;

    static {
    }

    private S3Event(String s, int v, String s1) {
    }

    @Override
    public String toString() {
        return this.event;
    }

    public static S3Event valueOf(String s) {
    }

    public static S3Event[] values() {
        return (S3Event[])S3Event.$VALUES.clone();
    }
}

