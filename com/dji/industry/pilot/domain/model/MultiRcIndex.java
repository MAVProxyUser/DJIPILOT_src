package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MultiRcIndex extends Enum {
    public static final enum MultiRcIndex MULTI_RC_A;
    public static final enum MultiRcIndex MULTI_RC_B;
    public static final enum MultiRcIndex UNKNOWN;
    private static final MultiRcIndex[] dny;
    private int value;

    static {
    }

    private MultiRcIndex(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static MultiRcIndex find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static MultiRcIndex valueOf(String s) {
    }

    public static MultiRcIndex[] values() {
        return (MultiRcIndex[])MultiRcIndex.dny.clone();
    }
}

