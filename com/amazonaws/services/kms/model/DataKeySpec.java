package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataKeySpec extends Enum {
    private static final DataKeySpec[] $VALUES;
    public static final enum DataKeySpec AES_128;
    public static final enum DataKeySpec AES_256;
    private static final Map enumMap;
    private String value;

    static {
    }

    private DataKeySpec(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static DataKeySpec fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static DataKeySpec valueOf(String s) {
    }

    public static DataKeySpec[] values() {
    }
}

