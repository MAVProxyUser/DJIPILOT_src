package com.mapbox.mapboxsdk.style.sources;

import com.mapbox.mapboxsdk.LibraryLoader;

public abstract class Source {
    private static final String TAG;
    protected boolean detached;
    private long nativePtr;

    static {
        LibraryLoader.load();
    }

    public Source() {
    }

    protected Source(long v) {
    }

    protected void checkThread() {
    }

    public String getAttribution() {
        this.checkThread();
        return this.nativeGetAttribution();
    }

    public String getId() {
    }

    public Integer getMaxOverscaleFactorForParentTiles() {
    }

    public Long getMinimumTileUpdateInterval() {
    }

    public long getNativePtr() {
    }

    public Integer getPrefetchZoomDelta() {
    }

    public Boolean isVolatile() {
    }

    protected native String nativeGetAttribution() {
    }

    protected native String nativeGetId() {
    }

    protected native Integer nativeGetMaxOverscaleFactorForParentTiles() {
    }

    protected native Long nativeGetMinimumTileUpdateInterval() {
    }

    protected native Integer nativeGetPrefetchZoomDelta() {
    }

    protected native Boolean nativeIsVolatile() {
    }

    protected native void nativeSetMaxOverscaleFactorForParentTiles(Integer arg1) {
    }

    protected native void nativeSetMinimumTileUpdateInterval(Long arg1) {
    }

    protected native void nativeSetPrefetchZoomDelta(Integer arg1) {
    }

    protected native void nativeSetVolatile(Boolean arg1) {
    }

    public void setDetached() {
        this.detached = true;
    }

    public void setMaxOverscaleFactorForParentTiles(Integer integer0) {
    }

    public void setMinimumTileUpdateInterval(Long long0) {
    }

    public void setPrefetchZoomDelta(Integer integer0) {
    }

    public void setVolatile(Boolean boolean0) {
        this.nativeSetVolatile(boolean0);
    }
}

