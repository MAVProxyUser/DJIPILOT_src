package com.autonavi.base.amap.mapcore.message;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.ae.gmap.GLMapState;

public class MoveGestureMapMessage extends AbstractGestureMapMessage {
    private static final SynchronizedPool M_POOL;
    static int newCount;
    public float touchDeltaX;
    public float touchDeltaY;

    static {
    }

    public MoveGestureMapMessage(int v, float f, float f1) {
    }

    public static void destory() {
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public int getType() {
    }

    public static MoveGestureMapMessage obtain(int v, float f, float f1) {
        MoveGestureMapMessage moveGestureMapMessage0;
        Class class0 = MoveGestureMapMessage.class;
        synchronized(class0) {
            moveGestureMapMessage0 = (MoveGestureMapMessage)MoveGestureMapMessage.M_POOL.acquire();
            if(moveGestureMapMessage0 == null) {
                moveGestureMapMessage0 = new MoveGestureMapMessage(v, f, f1);
            }
            else {
                moveGestureMapMessage0.reset();
                moveGestureMapMessage0.setParams(v, f, f1);
            }
        }
        return moveGestureMapMessage0;
    }

    public void recycle() {
    }

    @Override  // com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage
    public void runCameraUpdate(GLMapState gLMapState0) {
        int v = (int)this.touchDeltaX;
        int v1 = (int)this.touchDeltaY;
        float f = (float)(this.width >> 1);
        float f1 = (float)(this.height >> 1);
        if(this.isUseAnchor) {
            f = (float)this.anchorX;
            f1 = (float)this.anchorY;
        }
        IPoint iPoint0 = IPoint.obtain();
        this.win2geo(gLMapState0, ((int)(f - ((float)v))), ((int)(f1 - ((float)v1))), iPoint0);
        gLMapState0.setMapGeoCenter(((double)iPoint0.x), ((double)iPoint0.y));
        gLMapState0.recalculate();
        iPoint0.recycle();
    }

    private void setParams(int v, float f, float f1) {
    }
}

