package com.amazonaws.auth;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SignatureVersion extends Enum {
    private static final SignatureVersion[] $VALUES;
    public static final enum SignatureVersion V1;
    public static final enum SignatureVersion V2;
    private String value;

    static {
    }

    private SignatureVersion(String s, int v, String s1) {
    }

    @Override
    public String toString() {
    }

    public static SignatureVersion valueOf(String s) {
    }

    public static SignatureVersion[] values() {
    }
}

