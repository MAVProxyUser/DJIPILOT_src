package com.autonavi.base.amap.mapcore.message;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;
import com.autonavi.base.ae.gmap.GLMapState;

public class RotateGestureMapMessage extends AbstractGestureMapMessage {
    private static final SynchronizedPool M_POOL;
    public float angleDelta;
    public int pivotX;
    public int pivotY;

    static {
    }

    public RotateGestureMapMessage(int v, float f, int v1, int v2) {
    }

    public static void destory() {
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public int getType() {
    }

    public static RotateGestureMapMessage obtain(int v, float f, int v1, int v2) {
    }

    public void recycle() {
        RotateGestureMapMessage.M_POOL.release(this);
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public void runCameraUpdate(GLMapState gLMapState0) {
    }

    private void setParams(int v, float f, int v1, int v2) {
        this.setState(v);
        this.angleDelta = f;
        this.pivotX = v1;
        this.pivotY = v2;
    }
}

