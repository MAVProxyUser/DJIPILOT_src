package com.dji.industry.pilot.domain.model.media;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FilterMode extends Enum {
    public static final enum FilterMode ALL;
    public static final enum FilterMode GIF;
    public static final enum FilterMode IMAGES;
    public static final enum FilterMode NO_VIDEO;
    public static final enum FilterMode VIDEO;
    private static final FilterMode[] dpD;

    static {
    }

    private FilterMode(String s, int v) {
    }

    public static FilterMode valueOf(String s) {
    }

    public static FilterMode[] values() {
    }
}

