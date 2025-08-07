package com.airbnb.lottie;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RenderMode extends Enum {
    public static final enum RenderMode AUTOMATIC;
    public static final enum RenderMode HARDWARE;
    public static final enum RenderMode SOFTWARE;
    private static final RenderMode[] bex;

    static {
    }

    private RenderMode(String s, int v) {
        super(s, v);
    }

    public static RenderMode valueOf(String s) {
    }

    public static RenderMode[] values() {
    }
}

