package com.autonavi.base.amap.mapcore.message;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;
import com.autonavi.base.ae.gmap.GLMapState;

public class ScaleGestureMapMessage extends AbstractGestureMapMessage {
    private static final SynchronizedPool M_POOL;
    public int pivotX;
    public int pivotY;
    public float scaleDelta;

    static {
        ScaleGestureMapMessage.M_POOL = new SynchronizedPool(0x100);
    }

    public ScaleGestureMapMessage(int v, float f, int v1, int v2) {
    }

    public static void destory() {
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public int getType() {
        return 1;
    }

    public static ScaleGestureMapMessage obtain(int v, float f, int v1, int v2) {
    }

    public void recycle() {
        ScaleGestureMapMessage.M_POOL.release(this);
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public void runCameraUpdate(GLMapState gLMapState0) {
    }

    private void setMapZoomer(GLMapState gLMapState0) {
    }

    private void setParams(int v, float f, int v1, int v2) {
    }
}

