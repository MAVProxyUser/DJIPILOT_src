package com.amazonaws.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Base64 extends Enum {
    private static final Base64[] $VALUES;
    private static final Base64Codec CODEC;

    static {
    }

    private Base64(String s, int v) {
        super(s, v);
    }

    public static byte[] decode(String s) {
    }

    public static byte[] decode(byte[] arr_b) {
    }

    public static byte[] encode(byte[] arr_b) {
    }

    public static String encodeAsString(byte[] arr_b) {
    }

    public static Base64 valueOf(String s) {
        return (Base64)Enum.valueOf(Base64.class, s);
    }

    public static Base64[] values() {
    }
}

