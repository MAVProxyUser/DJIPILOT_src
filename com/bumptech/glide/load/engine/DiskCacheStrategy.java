package com.bumptech.glide.load.engine;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DiskCacheStrategy extends Enum {
    public static final enum DiskCacheStrategy ALL;
    public static final enum DiskCacheStrategy NONE;
    public static final enum DiskCacheStrategy RESULT;
    public static final enum DiskCacheStrategy SOURCE;
    private static final DiskCacheStrategy[] buX;
    private final boolean cacheResult;
    private final boolean cacheSource;

    static {
        DiskCacheStrategy.ALL = new DiskCacheStrategy("ALL", 0, true, true);
        DiskCacheStrategy.NONE = new DiskCacheStrategy("NONE", 1, false, false);
        DiskCacheStrategy.SOURCE = new DiskCacheStrategy("SOURCE", 2, true, false);
        DiskCacheStrategy.RESULT = new DiskCacheStrategy("RESULT", 3, false, true);
        DiskCacheStrategy.buX = new DiskCacheStrategy[]{DiskCacheStrategy.ALL, DiskCacheStrategy.NONE, DiskCacheStrategy.SOURCE, DiskCacheStrategy.RESULT};
    }

    private DiskCacheStrategy(String s, int v, boolean z, boolean z1) {
    }

    public boolean cacheResult() {
        return this.cacheResult;
    }

    public boolean cacheSource() {
    }

    public static DiskCacheStrategy valueOf(String s) {
    }

    public static DiskCacheStrategy[] values() {
    }
}

