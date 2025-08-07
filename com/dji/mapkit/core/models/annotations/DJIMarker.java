package com.dji.mapkit.core.models.annotations;

import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;

public abstract class DJIMarker {
    protected DJILatLng gUI;
    private float gUJ;
    private DJIMarkerOptions gUK;
    private Object object;

    public void Kkkkk(DJILatLng dJILatLng0) {
    }

    public abstract void Kkkkkkkkkkkkkk(DJILatLng arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptor arg1);

    public void az(float f) {
        this.gUJ = f;
    }

    public DJILatLng bSs() {
    }

    public float getRotation() {
        return this.gUJ;
    }

    public Object getTag() {
    }

    public abstract String getTitle();

    public abstract void hideInfoWindow();

    public abstract boolean isDraggable();

    public abstract boolean isInfoWindowShown();

    public abstract boolean isVisible();

    public abstract void remove();

    public abstract void setAnchor(float arg1, float arg2);

    public abstract void setDraggable(boolean arg1);

    public abstract void setRotation(float arg1);

    public void setTag(Object object0) {
    }

    public abstract void setTitle(String arg1);

    public abstract void setVisible(boolean arg1);

    public abstract void showInfoWindow();
}

