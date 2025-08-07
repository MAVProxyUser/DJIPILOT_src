package com.amap.api.maps.model;

import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IMarker;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import java.util.ArrayList;

public final class Marker extends BasePointOverlay {
    private IMarker markerDelegate;

    public Marker(IMarker iMarker0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAlpha() {
    }

    public float getAnchorU() {
    }

    public float getAnchorV() {
    }

    public int getDisplayLevel() {
        IMarkerAction iMarkerAction0 = this.markerDelegate.getIMarkerAction();
        return iMarkerAction0 == null ? 5 : iMarkerAction0.getDisplayLevel();
    }

    public IPoint getGeoPoint() {
        return this.markerDelegate.getGeoPoint();
    }

    public ArrayList getIcons() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getId() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public Object getObject() {
    }

    public MarkerOptions getOptions() {
    }

    public int getPeriod() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public LatLng getPosition() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public float getRotateAngle() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getSnippet() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getTitle() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    public void hideInfoWindow() {
    }

    public boolean isClickable() {
    }

    public boolean isDraggable() {
    }

    public boolean isFlat() {
    }

    public boolean isInfoWindowAutoOverturn() {
    }

    public boolean isInfoWindowEnable() {
    }

    public boolean isInfoWindowShown() {
    }

    public boolean isPerspective() {
        try {
            return this.markerDelegate.isPerspective();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return false;
        }
    }

    public boolean isRemoved() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public boolean isVisible() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void remove() {
    }

    public void setAlpha(float f) {
    }

    public void setAnchor(float f, float f1) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setAnimation(Animation animation0) {
    }

    public void setAnimationListener(AnimationListener animation$AnimationListener0) {
    }

    public void setAutoOverturnInfoWindow(boolean z) {
    }

    public void setBelowMaskLayer(boolean z) {
    }

    public void setClickable(boolean z) {
    }

    public void setDisplayLevel(int v) {
    }

    public void setDraggable(boolean z) {
    }

    public void setFixingPointEnable(boolean z) {
    }

    public void setFlat(boolean z) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setGeoPoint(IPoint iPoint0) {
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor0) {
    }

    public void setIcons(ArrayList arrayList0) {
    }

    public void setInfoWindowEnable(boolean z) {
    }

    public void setMarkerOptions(MarkerOptions markerOptions0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setObject(Object object0) {
        this.markerDelegate.setObject(object0);
    }

    public void setPeriod(int v) {
        try {
            this.markerDelegate.setPeriod(v);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setPerspective(boolean z) {
        try {
            this.markerDelegate.setPerspective(z);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setPosition(LatLng latLng0) {
    }

    public void setPositionByPixels(int v, int v1) {
        this.markerDelegate.setPositionByPixels(v, v1);
    }

    public void setPositionNotUpdate(LatLng latLng0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setRotateAngle(float f) {
    }

    public void setRotateAngleNotUpdate(float f) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setSnippet(String s) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setTitle(String s) {
    }

    public void setToTop() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void showInfoWindow() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public boolean startAnimation() {
    }
}

