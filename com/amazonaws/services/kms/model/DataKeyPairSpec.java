package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataKeyPairSpec extends Enum {
    private static final DataKeyPairSpec[] $VALUES;
    public static final enum DataKeyPairSpec ECC_NIST_P256;
    public static final enum DataKeyPairSpec ECC_NIST_P384;
    public static final enum DataKeyPairSpec ECC_NIST_P521;
    public static final enum DataKeyPairSpec ECC_SECG_P256K1;
    public static final enum DataKeyPairSpec RSA_2048;
    public static final enum DataKeyPairSpec RSA_3072;
    public static final enum DataKeyPairSpec RSA_4096;
    private static final Map enumMap;
    private String value;

    static {
    }

    private DataKeyPairSpec(String s, int v, String s1) {
    }

    public static DataKeyPairSpec fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static DataKeyPairSpec valueOf(String s) {
    }

    public static DataKeyPairSpec[] values() {
    }
}

