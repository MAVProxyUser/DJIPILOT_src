package com.autonavi.base.amap.mapcore.interfaces;

import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.autonavi.amap.mapcore.animation.GLAnimation;

public interface IAnimation {
    void setAnimation(GLAnimation arg1);

    void setAnimationListener(AnimationListener arg1);

    boolean startAnimation();
}

