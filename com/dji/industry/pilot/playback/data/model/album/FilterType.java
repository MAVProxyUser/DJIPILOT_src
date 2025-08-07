package com.dji.industry.pilot.playback.data.model.album;

import dji.sdk.media.order.MediaFilter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FilterType extends Enum {
    public static final enum FilterType ALL;
    public static final enum FilterType PHOTO;
    public static final enum FilterType VIDEO;
    private static final FilterType[] gfC;
    private int mValue;

    static {
    }

    private FilterType(String s, int v, int v1) {
        super(s, v);
        this.mValue = v1;
    }

    public static FilterType find(int v) {
    }

    public static MediaFilter getMediaFilter(FilterType filterType0) {
    }

    public int value() {
    }

    public static FilterType valueOf(String s) {
    }

    public static FilterType[] values() {
    }
}

