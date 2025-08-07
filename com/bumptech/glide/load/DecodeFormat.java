package com.bumptech.glide.load;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DecodeFormat extends Enum {
    public static final enum DecodeFormat ALWAYS_ARGB_8888;
    public static final DecodeFormat DEFAULT;
    public static final enum DecodeFormat PREFER_ARGB_8888;
    public static final enum DecodeFormat PREFER_RGB_565;
    private static final DecodeFormat[] bun;

    static {
    }

    private DecodeFormat(String s, int v) {
    }

    public static DecodeFormat valueOf(String s) {
    }

    public static DecodeFormat[] values() {
    }
}

