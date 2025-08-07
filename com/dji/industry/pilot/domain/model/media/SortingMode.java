package com.dji.industry.pilot.domain.model.media;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SortingMode extends Enum {
    public static final enum SortingMode DATE;
    public static final enum SortingMode NAME;
    public static final enum SortingMode SIZE;
    public static final enum SortingMode TYPE;
    private static final SortingMode[] dpI;
    int value;

    static {
    }

    private SortingMode(String s, int v, int v1) {
    }

    public static SortingMode fromValue(int v) {
    }

    public int getValue() {
    }

    public static SortingMode valueOf(String s) {
    }

    public static SortingMode[] values() {
    }
}

