package com.autonavi.amap.mapcore;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;

public class DPoint {
    private static final SynchronizedPool M_POOL;
    public double x;
    public double y;

    static {
        DPoint.M_POOL = new SynchronizedPool(0x20);
    }

    public DPoint() {
    }

    public DPoint(double f, double f1) {
    }

    public static DPoint obtain() {
    }

    public static DPoint obtain(double f, double f1) {
    }

    public void recycle() {
    }

    private void set(double f, double f1) {
    }
}

