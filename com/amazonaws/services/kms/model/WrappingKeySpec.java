package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WrappingKeySpec extends Enum {
    private static final WrappingKeySpec[] $VALUES;
    public static final enum WrappingKeySpec RSA_2048;
    private static final Map enumMap;
    private String value;

    static {
        WrappingKeySpec.RSA_2048 = new WrappingKeySpec("RSA_2048", 0, "RSA_2048");
        WrappingKeySpec.$VALUES = new WrappingKeySpec[]{WrappingKeySpec.RSA_2048};
        WrappingKeySpec.enumMap = new HashMap();
        WrappingKeySpec.enumMap.put("RSA_2048", WrappingKeySpec.RSA_2048);
    }

    private WrappingKeySpec(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static WrappingKeySpec fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static WrappingKeySpec valueOf(String s) {
    }

    public static WrappingKeySpec[] values() {
    }
}

