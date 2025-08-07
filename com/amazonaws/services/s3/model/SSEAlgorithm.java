package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SSEAlgorithm extends Enum {
    private static final SSEAlgorithm[] $VALUES;
    public static final enum SSEAlgorithm AES256;
    public static final enum SSEAlgorithm KMS;
    private final String algorithm;

    static {
    }

    private SSEAlgorithm(String s, int v, String s1) {
    }

    public static SSEAlgorithm fromString(String s) {
    }

    public String getAlgorithm() {
    }

    public static SSEAlgorithm getDefault() {
    }

    @Override
    public String toString() {
    }

    public static SSEAlgorithm valueOf(String s) {
    }

    public static SSEAlgorithm[] values() {
    }
}

