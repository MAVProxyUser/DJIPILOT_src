package com.autonavi.base.amap.mapcore.message;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;
import com.autonavi.base.ae.gmap.GLMapState;

public class HoverGestureMapMessage extends AbstractGestureMapMessage {
    private static final SynchronizedPool M_POOL;
    public float angleDelta;

    static {
    }

    public HoverGestureMapMessage(int v, float f) {
    }

    public static void destory() {
        HoverGestureMapMessage.M_POOL.destory();
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public int getType() {
    }

    public static HoverGestureMapMessage obtain(int v, float f) {
    }

    public void recycle() {
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public void runCameraUpdate(GLMapState gLMapState0) {
        float f = gLMapState0.getCameraDegree() + this.angleDelta;
        if((f < 0.0f)) {
            f = 0.0f;
        }
        else if((f > 80.0f)) {
            f = 80.0f;
        }
        else if(((gLMapState0.getCameraDegree() > 40.0f)) && ((f > 40.0f)) && ((gLMapState0.getCameraDegree() > f))) {
            f = 40.0f;
        }
        gLMapState0.setCameraDegree(f);
        gLMapState0.recalculate();
    }

    private void setParams(int v, float f) {
    }
}

