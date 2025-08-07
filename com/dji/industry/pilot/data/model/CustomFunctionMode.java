package com.dji.industry.pilot.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CustomFunctionMode extends Enum {
    public static final enum CustomFunctionMode CUSTOM_MODE_A;
    public static final enum CustomFunctionMode CUSTOM_MODE_T;
    private static final CustomFunctionMode[] cLx;
    int mValue;

    static {
    }

    private CustomFunctionMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public int value() {
    }

    public static CustomFunctionMode valueOf(String s) {
        return (CustomFunctionMode)Enum.valueOf(CustomFunctionMode.class, s);
    }

    public static CustomFunctionMode[] values() {
    }
}

