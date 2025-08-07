package com.autonavi.amap.api.mapcore;

import android.graphics.Point;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;

public interface IGLMapState {
    float getCameraDegree();

    float getMapAngle();

    DPoint getMapGeoCenter();

    void getMapGeoCenter(IPoint arg1);

    float getMapZoomer();

    void recalculate();

    void recycle();

    void screenToP20Point(int arg1, int arg2, Point arg3);

    void setCameraDegree(float arg1);

    void setMapAngle(float arg1);

    void setMapGeoCenter(double arg1, double arg2);

    void setMapZoomer(float arg1);
}

