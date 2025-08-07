package com.bumptech.glide;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MemoryCategory extends Enum {
    public static final enum MemoryCategory HIGH;
    public static final enum MemoryCategory LOW;
    public static final enum MemoryCategory NORMAL;
    private static final MemoryCategory[] brF;
    private float multiplier;

    static {
    }

    private MemoryCategory(String s, int v, float f) {
    }

    public float getMultiplier() {
    }

    public static MemoryCategory valueOf(String s) {
    }

    public static MemoryCategory[] values() {
    }
}

