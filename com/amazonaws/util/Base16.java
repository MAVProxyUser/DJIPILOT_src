package com.amazonaws.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Base16 extends Enum {
    private static final Base16[] $VALUES;
    private static final Base16Codec CODEC;

    static {
        Base16.$VALUES = new Base16[0];
        Base16.CODEC = new Base16Codec();
    }

    private Base16(String s, int v) {
    }

    public static byte[] decode(String s) {
    }

    public static byte[] decode(byte[] arr_b) {
        return arr_b == null || arr_b.length == 0 ? arr_b : Base16.CODEC.decode(arr_b, arr_b.length);
    }

    public static byte[] encode(byte[] arr_b) {
    }

    public static String encodeAsString(byte[] arr_b) {
    }

    public static Base16 valueOf(String s) {
    }

    public static Base16[] values() {
    }
}

