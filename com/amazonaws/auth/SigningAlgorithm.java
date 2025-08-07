package com.amazonaws.auth;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SigningAlgorithm extends Enum {
    private static final SigningAlgorithm[] $VALUES;
    public static final enum SigningAlgorithm HmacSHA1;
    public static final enum SigningAlgorithm HmacSHA256;

    static {
    }

    private SigningAlgorithm(String s, int v) {
    }

    public static SigningAlgorithm valueOf(String s) {
    }

    public static SigningAlgorithm[] values() {
        return (SigningAlgorithm[])SigningAlgorithm.$VALUES.clone();
    }
}

