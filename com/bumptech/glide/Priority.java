package com.bumptech.glide;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Priority extends Enum {
    public static final enum Priority HIGH;
    public static final enum Priority IMMEDIATE;
    public static final enum Priority LOW;
    public static final enum Priority NORMAL;
    private static final Priority[] brG;
    public static final enum Priority priority;

    static {
    }

    private Priority(String s, int v) {
    }

    public static Priority valueOf(String s) {
    }

    public static Priority[] values() {
    }
}

