package com.autonavi.amap.mapcore.interfaces;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;

public interface IMarkerAction {
    float getAlpha();

    int getDisplayLevel();

    MarkerOptions getOptions();

    boolean isClickable();

    boolean isInfoWindowAutoOverturn();

    boolean isInfoWindowEnable();

    void setAlpha(float arg1);

    void setAutoOverturnInfoWindow(boolean arg1);

    void setClickable(boolean arg1);

    void setDisplayLevel(int arg1);

    void setFixingPointEnable(boolean arg1);

    void setInfoWindowEnable(boolean arg1);

    void setMarkerOptions(MarkerOptions arg1);

    void setPositionNotUpdate(LatLng arg1);

    void setRotateAngleNotUpdate(float arg1);

    void setSnippet(String arg1);

    void setTitle(String arg1);
}

