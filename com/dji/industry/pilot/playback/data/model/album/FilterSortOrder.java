package com.dji.industry.pilot.playback.data.model.album;

import dji.sdk.media.order.MediaSizeOrder;
import dji.sdk.media.order.MediaTimeOrder;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FilterSortOrder extends Enum {
    public static final enum FilterSortOrder ASC;
    public static final enum FilterSortOrder DESC;
    private static final FilterSortOrder[] gfB;
    private int mValue;

    static {
    }

    private FilterSortOrder(String s, int v, int v1) {
    }

    public static FilterSortOrder find(int v) {
    }

    public static MediaSizeOrder getMediaSizeOrder(FilterSortOrder filterSortOrder0) {
    }

    public static MediaTimeOrder getMediaTimeOrder(FilterSortOrder filterSortOrder0) {
    }

    public int value() {
    }

    public static FilterSortOrder valueOf(String s) {
        return (FilterSortOrder)Enum.valueOf(FilterSortOrder.class, s);
    }

    public static FilterSortOrder[] values() {
        return (FilterSortOrder[])FilterSortOrder.gfB.clone();
    }
}

