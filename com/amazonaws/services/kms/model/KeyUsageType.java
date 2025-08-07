package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class KeyUsageType extends Enum {
    private static final KeyUsageType[] $VALUES;
    public static final enum KeyUsageType ENCRYPT_DECRYPT;
    public static final enum KeyUsageType SIGN_VERIFY;
    private static final Map enumMap;
    private String value;

    static {
    }

    private KeyUsageType(String s, int v, String s1) {
    }

    public static KeyUsageType fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static KeyUsageType valueOf(String s) {
    }

    public static KeyUsageType[] values() {
    }
}

