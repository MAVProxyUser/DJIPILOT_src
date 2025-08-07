package com.autonavi.amap.api.mapcore;

import com.amap.api.maps.AMap.CancelableCallback;

public interface IGLMapEngine {
    void addGroupAnimation(int arg1, int arg2, float arg3, int arg4, int arg5, int arg6, int arg7, CancelableCallback arg8);

    IGLMapState getNewMapState(int arg1);
}

