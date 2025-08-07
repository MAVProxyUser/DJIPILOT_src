package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EncryptionAlgorithmSpec extends Enum {
    private static final EncryptionAlgorithmSpec[] $VALUES;
    public static final enum EncryptionAlgorithmSpec RSAES_OAEP_SHA_1;
    public static final enum EncryptionAlgorithmSpec RSAES_OAEP_SHA_256;
    public static final enum EncryptionAlgorithmSpec SYMMETRIC_DEFAULT;
    private static final Map enumMap;
    private String value;

    static {
        EncryptionAlgorithmSpec.SYMMETRIC_DEFAULT = new EncryptionAlgorithmSpec("SYMMETRIC_DEFAULT", 0, "SYMMETRIC_DEFAULT");
        EncryptionAlgorithmSpec.RSAES_OAEP_SHA_1 = new EncryptionAlgorithmSpec("RSAES_OAEP_SHA_1", 1, "RSAES_OAEP_SHA_1");
        EncryptionAlgorithmSpec.RSAES_OAEP_SHA_256 = new EncryptionAlgorithmSpec("RSAES_OAEP_SHA_256", 2, "RSAES_OAEP_SHA_256");
        EncryptionAlgorithmSpec.$VALUES = new EncryptionAlgorithmSpec[]{EncryptionAlgorithmSpec.SYMMETRIC_DEFAULT, EncryptionAlgorithmSpec.RSAES_OAEP_SHA_1, EncryptionAlgorithmSpec.RSAES_OAEP_SHA_256};
        EncryptionAlgorithmSpec.enumMap = new HashMap();
        EncryptionAlgorithmSpec.enumMap.put("SYMMETRIC_DEFAULT", EncryptionAlgorithmSpec.SYMMETRIC_DEFAULT);
        EncryptionAlgorithmSpec.enumMap.put("RSAES_OAEP_SHA_1", EncryptionAlgorithmSpec.RSAES_OAEP_SHA_1);
        EncryptionAlgorithmSpec.enumMap.put("RSAES_OAEP_SHA_256", EncryptionAlgorithmSpec.RSAES_OAEP_SHA_256);
    }

    private EncryptionAlgorithmSpec(String s, int v, String s1) {
    }

    public static EncryptionAlgorithmSpec fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static EncryptionAlgorithmSpec valueOf(String s) {
        return (EncryptionAlgorithmSpec)Enum.valueOf(EncryptionAlgorithmSpec.class, s);
    }

    public static EncryptionAlgorithmSpec[] values() {
    }
}

