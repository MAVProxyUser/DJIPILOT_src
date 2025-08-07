package com.alibaba.sdk.android.oss.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ObjectPermission extends Enum {
    public static final enum ObjectPermission Default;
    public static final enum ObjectPermission Private;
    public static final enum ObjectPermission PublicRead;
    public static final enum ObjectPermission PublicReadWrite;
    public static final enum ObjectPermission Unknown;
    private static final ObjectPermission[] bpO;
    private String permissionString;

    static {
    }

    private ObjectPermission(String s, int v, String s1) {
    }

    public static ObjectPermission parsePermission(String s) {
    }

    @Override
    public String toString() {
    }

    public static ObjectPermission valueOf(String s) {
        return (ObjectPermission)Enum.valueOf(ObjectPermission.class, s);
    }

    public static ObjectPermission[] values() {
    }
}

