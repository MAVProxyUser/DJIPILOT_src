package com.autonavi.base.amap.api.mapcore;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;

public abstract class BaseOverlayImp implements InfoWindowCalculate {
    public abstract void destroy();

    public abstract String getId();

    public abstract Object getObject();

    public abstract LatLng getPosition();

    public abstract float getRotateAngle();

    public abstract String getSnippet();

    public abstract String getTitle();

    public boolean isDraggable() {
    }

    public boolean isInfoWindowAutoOverturn() {
        return false;
    }

    public abstract boolean isVisible();

    public abstract boolean remove();

    public abstract void setAnimation(Animation arg1);

    public abstract void setGeoPoint(IPoint arg1);

    public abstract void setObject(Object arg1);

    public abstract void setPosition(LatLng arg1);

    public abstract void setRotateAngle(float arg1);

    public abstract void setSnippet(String arg1);

    public abstract void setTitle(String arg1);

    public abstract void setVisible(boolean arg1);
}

