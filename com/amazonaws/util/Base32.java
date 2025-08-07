package com.amazonaws.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Base32 extends Enum {
    private static final Base32[] $VALUES;
    private static final Base32Codec CODEC;

    static {
    }

    private Base32(String s, int v) {
    }

    public static byte[] decode(String s) {
    }

    public static byte[] decode(byte[] arr_b) {
    }

    public static byte[] encode(byte[] arr_b) {
    }

    public static String encodeAsString(byte[] arr_b) {
    }

    public static Base32 valueOf(String s) {
    }

    public static Base32[] values() {
        return (Base32[])Base32.$VALUES.clone();
    }
}

