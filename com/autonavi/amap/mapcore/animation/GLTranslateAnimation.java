package com.autonavi.amap.mapcore.animation;

import com.amap.api.maps.model.LatLng;

public class GLTranslateAnimation extends GLAnimation {
    public double mCurXDelta;
    public double mCurYDelta;
    public double mFromXDelta;
    public double mFromYDelta;
    public double mToXDelta;
    public double mToYDelta;

    public GLTranslateAnimation(LatLng latLng0) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    protected void applyTransformation(float f, GLTransformation gLTransformation0) {
    }

    public void setFromPoint(LatLng latLng0) {
    }
}

