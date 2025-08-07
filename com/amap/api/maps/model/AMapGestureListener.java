package com.amap.api.maps.model;

public interface AMapGestureListener {
    void onDoubleTap(float arg1, float arg2);

    void onDown(float arg1, float arg2);

    void onFling(float arg1, float arg2);

    void onLongPress(float arg1, float arg2);

    void onMapStable();

    void onScroll(float arg1, float arg2);

    void onSingleTap(float arg1, float arg2);

    void onUp(float arg1, float arg2);
}

