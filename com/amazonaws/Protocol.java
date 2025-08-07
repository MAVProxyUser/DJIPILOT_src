package com.amazonaws;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Protocol extends Enum {
    private static final Protocol[] $VALUES;
    public static final enum Protocol HTTP;
    public static final enum Protocol HTTPS;
    private final String protocol;

    static {
    }

    private Protocol(String s, int v, String s1) {
    }

    @Override
    public String toString() {
        return this.protocol;
    }

    public static Protocol valueOf(String s) {
    }

    public static Protocol[] values() {
    }
}

