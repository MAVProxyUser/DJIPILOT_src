package com.autonavi.base.amap.mapcore.interfaces;

import com.autonavi.base.ae.gmap.GLMapState;

public interface IAMapListener {
    void afterAnimation();

    void afterDrawFrame(int arg1, GLMapState arg2);

    void afterDrawLabel(int arg1, GLMapState arg2);

    void afterRendererOver(int arg1, GLMapState arg2);

    void beforeDrawLabel(int arg1, GLMapState arg2);
}

