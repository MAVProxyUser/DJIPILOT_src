package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class KeyManagerType extends Enum {
    private static final KeyManagerType[] $VALUES;
    public static final enum KeyManagerType AWS;
    public static final enum KeyManagerType CUSTOMER;
    private static final Map enumMap;
    private String value;

    static {
    }

    private KeyManagerType(String s, int v, String s1) {
    }

    public static KeyManagerType fromValue(String s) {
        if(s != null && !s.isEmpty()) {
            if(KeyManagerType.enumMap.containsKey(s)) {
                return (KeyManagerType)KeyManagerType.enumMap.get(s);
            }
            throw new IllegalArgumentException("Cannot create enum from " + s + " value!");
        }
        throw new IllegalArgumentException("Value cannot be null or empty!");
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static KeyManagerType valueOf(String s) {
    }

    public static KeyManagerType[] values() {
    }
}

