package com.autonavi.amap.mapcore.interfaces;

import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.animation.Animation;

public interface IInfoWindowManager {
    void setInfoWindowAnimation(Animation arg1, AnimationListener arg2);

    void setInfoWindowAppearAnimation(Animation arg1);

    void setInfoWindowBackColor(int arg1);

    void setInfoWindowBackEnable(boolean arg1);

    void setInfoWindowBackScale(float arg1, float arg2);

    void setInfoWindowDisappearAnimation(Animation arg1);

    void setInfoWindowMovingAnimation(Animation arg1);

    void startAnimation();
}

