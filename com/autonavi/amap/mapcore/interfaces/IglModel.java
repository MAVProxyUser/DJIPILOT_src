package com.autonavi.amap.mapcore.interfaces;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;

public interface IglModel {
    void destroy();

    String getId();

    Object getObject();

    LatLng getPosition();

    float getRotateAngle();

    String getSnippet();

    String getTitle();

    boolean isVisible();

    boolean remove();

    void setAnimation(Animation arg1);

    void setGeoPoint(IPoint arg1);

    void setModelFixedLength(int arg1);

    void setObject(Object arg1);

    void setPosition(LatLng arg1);

    void setRotateAngle(float arg1);

    void setSnippet(String arg1);

    void setTitle(String arg1);

    void setVisible(boolean arg1);

    void setZoomLimit(float arg1);

    void showInfoWindow();

    boolean startAnimation();
}

