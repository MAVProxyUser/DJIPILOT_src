package com.dji.industry.pilot.nfz.models;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FilterSortBy extends Enum {
    public static final enum FilterSortBy DISTANCE;
    public static final enum FilterSortBy END_TIME;
    public static final enum FilterSortBy START_TIME;
    private static final FilterSortBy[] gan;
    private int mValue;

    static {
    }

    private FilterSortBy(String s, int v, int v1) {
    }

    public static FilterSortBy find(int v) {
    }

    public int value() {
    }

    public static FilterSortBy valueOf(String s) {
    }

    public static FilterSortBy[] values() {
        return (FilterSortBy[])FilterSortBy.gan.clone();
    }
}

