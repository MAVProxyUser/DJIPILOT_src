package com.dji.industry.pilot.playback.data.model.album;

import dji.sdk.media.order.MediaOrderType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FilterSortBy extends Enum {
    public static final enum FilterSortBy INDEX;
    public static final enum FilterSortBy SIZE;
    public static final enum FilterSortBy TIME;
    private static final FilterSortBy[] gfA;
    private int mValue;

    static {
    }

    private FilterSortBy(String s, int v, int v1) {
    }

    public static FilterSortBy find(int v) {
        FilterSortBy[] arr_filterSortBy = FilterSortBy.values();
        for(int v1 = 0; v1 < arr_filterSortBy.length; ++v1) {
            FilterSortBy filterSortBy0 = arr_filterSortBy[v1];
            if(filterSortBy0.mValue == v) {
                return filterSortBy0;
            }
        }
        return FilterSortBy.TIME;
    }

    public static MediaOrderType getMediaOrderType(FilterSortBy filterSortBy0) {
    }

    public int value() {
    }

    public static FilterSortBy valueOf(String s) {
    }

    public static FilterSortBy[] values() {
    }
}

