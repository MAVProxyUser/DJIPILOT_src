package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AlgorithmSpec extends Enum {
    private static final AlgorithmSpec[] $VALUES;
    public static final enum AlgorithmSpec RSAES_OAEP_SHA_1;
    public static final enum AlgorithmSpec RSAES_OAEP_SHA_256;
    public static final enum AlgorithmSpec RSAES_PKCS1_V1_5;
    private static final Map enumMap;
    private String value;

    static {
        AlgorithmSpec.RSAES_PKCS1_V1_5 = new AlgorithmSpec("RSAES_PKCS1_V1_5", 0, "RSAES_PKCS1_V1_5");
        AlgorithmSpec.RSAES_OAEP_SHA_1 = new AlgorithmSpec("RSAES_OAEP_SHA_1", 1, "RSAES_OAEP_SHA_1");
        AlgorithmSpec.RSAES_OAEP_SHA_256 = new AlgorithmSpec("RSAES_OAEP_SHA_256", 2, "RSAES_OAEP_SHA_256");
        AlgorithmSpec.$VALUES = new AlgorithmSpec[]{AlgorithmSpec.RSAES_PKCS1_V1_5, AlgorithmSpec.RSAES_OAEP_SHA_1, AlgorithmSpec.RSAES_OAEP_SHA_256};
        AlgorithmSpec.enumMap = new HashMap();
        AlgorithmSpec.enumMap.put("RSAES_PKCS1_V1_5", AlgorithmSpec.RSAES_PKCS1_V1_5);
        AlgorithmSpec.enumMap.put("RSAES_OAEP_SHA_1", AlgorithmSpec.RSAES_OAEP_SHA_1);
        AlgorithmSpec.enumMap.put("RSAES_OAEP_SHA_256", AlgorithmSpec.RSAES_OAEP_SHA_256);
    }

    private AlgorithmSpec(String s, int v, String s1) {
    }

    public static AlgorithmSpec fromValue(String s) {
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static AlgorithmSpec valueOf(String s) {
    }

    public static AlgorithmSpec[] values() {
    }
}

