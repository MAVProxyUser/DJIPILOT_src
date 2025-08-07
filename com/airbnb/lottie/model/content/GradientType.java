package com.airbnb.lottie.model.content;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GradientType extends Enum {
    public static final enum GradientType LINEAR;
    public static final enum GradientType RADIAL;
    private static final GradientType[] bhD;

    static {
    }

    private GradientType(String s, int v) {
    }

    public static GradientType valueOf(String s) {
    }

    public static GradientType[] values() {
    }
}

