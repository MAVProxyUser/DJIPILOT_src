package com.alibaba.sdk.android.oss.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StorageClass extends Enum {
    public static final enum StorageClass Archive;
    public static final enum StorageClass IA;
    public static final enum StorageClass Standard;
    public static final enum StorageClass Unknown;
    private static final StorageClass[] bpV;
    private String storageClassString;

    static {
    }

    private StorageClass(String s, int v, String s1) {
    }

    public static StorageClass parse(String s) {
    }

    @Override
    public String toString() {
    }

    public static StorageClass valueOf(String s) {
    }

    public static StorageClass[] values() {
    }
}

