package com.autonavi.amap.mapcore;

import android.graphics.Point;
import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;

public class IPoint extends Point implements Cloneable {
    private static final SynchronizedPool M_POOL;

    static {
    }

    public IPoint() {
    }

    public IPoint(int v, int v1) {
    }

    @Override
    public Object clone() {
        try {
            return (IPoint)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            cloneNotSupportedException0.printStackTrace();
            return null;
        }
    }

    public static IPoint obtain() {
    }

    public static IPoint obtain(int v, int v1) {
    }

    public void recycle() {
        IPoint.M_POOL.release(this);
    }
}

