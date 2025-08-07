package com.autonavi.base.ae.gmap.glanimation;

import android.graphics.Point;

public class AdglMapAnimPivotZoom extends AbstractAdglAnimation {
    private int beginCenterGeoX;
    private int beginCenterGeoY;
    private boolean hasCheckParams;
    private float mapLevelTo;
    private int pivotGeoX;
    private int pivotGeoY;
    private float winPivotX;
    private float winPivotY;
    private boolean zoomCenter;
    AbstractAdglAnimationParam1V zoomParam;

    public AdglMapAnimPivotZoom(int v) {
    }

    public void commitAnimation(Object object0) {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public void doAnimation(Object object0) {
    }

    public void reset() {
        this.isOver = false;
        this.hasCheckParams = false;
        this.zoomCenter = true;
        this.mapLevelTo = 0.0f;
        this.beginCenterGeoX = 0;
        this.beginCenterGeoY = 0;
        this.pivotGeoX = 0;
        this.pivotGeoY = 0;
        this.winPivotX = 0.0f;
        this.winPivotY = 0.0f;
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V0 = this.zoomParam;
        if(abstractAdglAnimationParam1V0 != null) {
            abstractAdglAnimationParam1V0.reset();
        }
    }

    public void setToMapZoomAndPivot(float f, int v, Point point0) {
    }
}

