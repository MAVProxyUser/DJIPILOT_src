package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StorageClass extends Enum {
    private static final StorageClass[] $VALUES;
    public static final enum StorageClass Glacier;
    public static final enum StorageClass IntelligentTiering;
    public static final enum StorageClass OneZoneInfrequentAccess;
    public static final enum StorageClass ReducedRedundancy;
    public static final enum StorageClass Standard;
    public static final enum StorageClass StandardInfrequentAccess;
    private final String storageClassId;

    static {
    }

    private StorageClass(String s, int v, String s1) {
    }

    public static StorageClass fromValue(String s) throws IllegalArgumentException {
    }

    @Override
    public String toString() {
    }

    public static StorageClass valueOf(String s) {
    }

    public static StorageClass[] values() {
        return (StorageClass[])StorageClass.$VALUES.clone();
    }
}

