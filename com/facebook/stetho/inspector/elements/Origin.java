package com.facebook.stetho.inspector.elements;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Origin extends Enum {
    private static final Origin[] $VALUES;
    public static final enum Origin INJECTED;
    public static final enum Origin INSPECTOR;
    public static final enum Origin REGULAR;
    public static final enum Origin USER_AGENT;
    private final String mValue;

    static {
    }

    private Origin(String s, int v, String s1) {
    }

    public String getProtocolValue() {
    }

    public static Origin valueOf(String s) {
    }

    public static Origin[] values() {
    }
}

