package com.autonavi.base.amap.mapcore.message;

import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.ae.gmap.AbstractMapMessage;
import com.autonavi.base.ae.gmap.GLMapState;

public abstract class AbstractGestureMapMessage extends AbstractMapMessage {
    public int anchorX;
    public int anchorY;
    public int height;
    public boolean isGestureScaleByMapCenter;
    public boolean isUseAnchor;
    private int state;
    public int width;

    public AbstractGestureMapMessage(int v) {
    }

    protected IPoint getAnchorGeoPoint(GLMapState gLMapState0, int v, int v1) {
    }

    public int getMapGestureState() {
    }

    @Override  // com.autonavi.base.ae.gmap.AbstractMapMessage
    public abstract int getType();

    public void reset() {
        this.width = 0;
        this.height = 0;
        this.state = 0;
        this.isGestureScaleByMapCenter = false;
        this.isUseAnchor = false;
        this.anchorX = 0;
        this.anchorY = 0;
    }

    public abstract void runCameraUpdate(GLMapState arg1);

    public void setState(int v) {
    }

    protected void win2geo(GLMapState gLMapState0, int v, int v1, IPoint iPoint0) {
    }
}

