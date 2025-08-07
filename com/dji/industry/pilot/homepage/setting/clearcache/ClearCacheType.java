package com.dji.industry.pilot.homepage.setting.clearcache;

import android.graphics.drawable.Drawable;
import dji.midware.util.ContextUtil;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
final class ClearCacheType extends Enum {
    public static final enum ClearCacheType eLD;
    public static final enum ClearCacheType eLE;
    public static final enum ClearCacheType eLF;
    public static final enum ClearCacheType eLG;
    private static final ClearCacheType[] eLH;
    private int itemColorResId;
    private int itemDrawableResId;
    private int itemStringResId;

    static {
    }

    private ClearCacheType(String s, int v, int v1, int v2, int v3) {
    }

    public Drawable aUn() {
        return ContextUtil.getContext().getDrawable(this.itemDrawableResId);
    }

    public String aUo() {
    }

    public int aUp() {
    }

    public static ClearCacheType valueOf(String s) {
    }

    public static ClearCacheType[] values() {
    }
}

