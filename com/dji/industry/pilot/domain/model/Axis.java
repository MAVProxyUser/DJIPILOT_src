package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Axis extends Enum {
    public static final enum Axis PITCH;
    public static final enum Axis ROLL;
    public static final enum Axis YAW;
    private static final Axis[] dkV;
    private int value;

    static {
    }

    private Axis(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static Axis find(int v) {
    }

    public int value() {
    }

    public static Axis valueOf(String s) {
    }

    public static Axis[] values() {
    }
}

