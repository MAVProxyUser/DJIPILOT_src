package io.rx_cache2;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Source extends Enum {
    public static final enum Source CLOUD;
    public static final enum Source MEMORY;
    public static final enum Source PERSISTENCE;
    private static final Source[] nqJ;

    static {
    }

    private Source(String s, int v) {
    }

    public static Source valueOf(String s) {
    }

    public static Source[] values() {
    }
}

