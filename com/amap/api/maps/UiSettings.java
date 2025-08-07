package com.amap.api.maps;

import com.autonavi.amap.mapcore.interfaces.IUiSettings;

public final class UiSettings {
    private final IUiSettings a;

    public UiSettings(IUiSettings iUiSettings0) {
    }

    public float getLogoMarginRate(int v) {
    }

    public int getLogoPosition() {
    }

    public int getZoomPosition() {
        try {
            return this.a.getZoomPosition();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 2;
        }
    }

    public boolean isCompassEnabled() {
    }

    public boolean isGestureScaleByMapCenter() {
    }

    public boolean isIndoorSwitchEnabled() {
    }

    public boolean isMyLocationButtonEnabled() {
    }

    public boolean isRotateGesturesEnabled() {
    }

    public boolean isScaleControlsEnabled() {
    }

    public boolean isScrollGesturesEnabled() {
        try {
            return this.a.isScrollGesturesEnabled();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return true;
        }
    }

    public boolean isTiltGesturesEnabled() {
    }

    public boolean isZoomControlsEnabled() {
    }

    public boolean isZoomGesturesEnabled() {
        try {
            return this.a.isZoomGesturesEnabled();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return true;
        }
    }

    public void setAllGesturesEnabled(boolean z) {
        try {
            this.a.setAllGesturesEnabled(z);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setCompassEnabled(boolean z) {
    }

    public void setGestureScaleByMapCenter(boolean z) {
    }

    public void setIndoorSwitchEnabled(boolean z) {
    }

    public final void setLogoBottomMargin(int v) {
    }

    protected void setLogoEnable(boolean z) {
    }

    public final void setLogoLeftMargin(int v) {
    }

    public final void setLogoMarginRate(int v, float f) {
    }

    public void setLogoPosition(int v) {
    }

    public void setMyLocationButtonEnabled(boolean z) {
    }

    public void setRotateGesturesEnabled(boolean z) {
    }

    public void setScaleControlsEnabled(boolean z) {
    }

    public void setScrollGesturesEnabled(boolean z) {
    }

    public void setTiltGesturesEnabled(boolean z) {
    }

    public void setZoomControlsEnabled(boolean z) {
    }

    public void setZoomGesturesEnabled(boolean z) {
    }

    public void setZoomInByScreenCenter(boolean z) {
        try {
            this.a.setZoomInByScreenCenter(z);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setZoomPosition(int v) {
    }
}

