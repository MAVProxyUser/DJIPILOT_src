package com.autonavi.base.amap.mapcore;

import android.graphics.PointF;
import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;

public class FPoint extends PointF {
    private static final SynchronizedPool M_POOL;

    static {
        FPoint.M_POOL = new SynchronizedPool(0x20);
    }

    public FPoint() {
    }

    public FPoint(float f, float f1) {
    }

    @Override  // android.graphics.PointF
    public boolean equals(Object object0) {
    }

    @Override  // android.graphics.PointF
    public int hashCode() {
    }

    public static FPoint obtain() {
    }

    public static FPoint obtain(float f, float f1) {
    }

    public void recycle() {
    }
}

