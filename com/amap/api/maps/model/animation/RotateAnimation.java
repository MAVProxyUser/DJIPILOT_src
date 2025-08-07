package com.amap.api.maps.model.animation;

import android.view.animation.Interpolator;

public class RotateAnimation extends Animation {
    public RotateAnimation(float f, float f1) {
    }

    public RotateAnimation(float f, float f1, float f2, float f3, float f4) {
    }

    @Override  // com.amap.api.maps.model.animation.Animation
    public void setDuration(long v) {
        this.glAnimation.setDuration(v);
    }

    @Override  // com.amap.api.maps.model.animation.Animation
    public void setInterpolator(Interpolator interpolator0) {
    }
}

