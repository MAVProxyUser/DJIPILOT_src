package com.dji.industry.pilot.domain.model.media;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SortingOrder extends Enum {
    public static final enum SortingOrder ASCENDING;
    public static final enum SortingOrder DESCENDING;
    private static final SortingOrder[] dpJ;
    int value;

    static {
    }

    private SortingOrder(String s, int v, int v1) {
    }

    public static SortingOrder fromValue(int v) {
        return v == 0 ? SortingOrder.ASCENDING : SortingOrder.DESCENDING;
    }

    public int getValue() {
    }

    public static SortingOrder valueOf(String s) {
    }

    public static SortingOrder[] values() {
    }
}

