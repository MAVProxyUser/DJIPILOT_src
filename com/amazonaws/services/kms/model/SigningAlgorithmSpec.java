package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SigningAlgorithmSpec extends Enum {
    private static final SigningAlgorithmSpec[] $VALUES;
    public static final enum SigningAlgorithmSpec ECDSA_SHA_256;
    public static final enum SigningAlgorithmSpec ECDSA_SHA_384;
    public static final enum SigningAlgorithmSpec ECDSA_SHA_512;
    public static final enum SigningAlgorithmSpec RSASSA_PKCS1_V1_5_SHA_256;
    public static final enum SigningAlgorithmSpec RSASSA_PKCS1_V1_5_SHA_384;
    public static final enum SigningAlgorithmSpec RSASSA_PKCS1_V1_5_SHA_512;
    public static final enum SigningAlgorithmSpec RSASSA_PSS_SHA_256;
    public static final enum SigningAlgorithmSpec RSASSA_PSS_SHA_384;
    public static final enum SigningAlgorithmSpec RSASSA_PSS_SHA_512;
    private static final Map enumMap;
    private String value;

    static {
    }

    private SigningAlgorithmSpec(String s, int v, String s1) {
    }

    public static SigningAlgorithmSpec fromValue(String s) {
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static SigningAlgorithmSpec valueOf(String s) {
        return (SigningAlgorithmSpec)Enum.valueOf(SigningAlgorithmSpec.class, s);
    }

    public static SigningAlgorithmSpec[] values() {
    }
}

