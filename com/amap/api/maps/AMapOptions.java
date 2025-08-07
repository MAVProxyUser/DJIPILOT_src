package com.amap.api.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps.model.CameraPosition;

public class AMapOptions implements Parcelable {
    public static final AMapOptionsCreator CREATOR;
    public static final int LOGO_MARGIN_BOTTOM;
    public static final int LOGO_MARGIN_LEFT;
    public static final int LOGO_MARGIN_RIGHT;
    public static final int LOGO_POSITION_BOTTOM_CENTER;
    public static final int LOGO_POSITION_BOTTOM_LEFT;
    public static final int LOGO_POSITION_BOTTOM_RIGHT;
    public static final int ZOOM_POSITION_RIGHT_BUTTOM;
    public static final int ZOOM_POSITION_RIGHT_CENTER;
    private int a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private CameraPosition h;
    private boolean i;
    private boolean j;
    private int k;

    static {
    }

    public AMapOptions camera(CameraPosition cameraPosition0) {
    }

    public AMapOptions compassEnabled(boolean z) {
        this.i = z;
        return this;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public CameraPosition getCamera() {
    }

    public boolean getCompassEnabled() {
    }

    public int getLogoPosition() {
    }

    public int getMapType() {
    }

    public boolean getRotateGesturesEnabled() {
    }

    public boolean getScaleControlsEnabled() {
    }

    public boolean getScrollGesturesEnabled() {
        return this.c;
    }

    public boolean getTiltGesturesEnabled() {
    }

    public boolean getZOrderOnTop() {
    }

    public boolean getZoomControlsEnabled() {
    }

    public boolean getZoomGesturesEnabled() {
    }

    public AMapOptions logoPosition(int v) {
        this.k = v;
        return this;
    }

    public AMapOptions mapType(int v) {
    }

    public AMapOptions rotateGesturesEnabled(boolean z) {
    }

    public AMapOptions scaleControlsEnabled(boolean z) {
    }

    public AMapOptions scrollGesturesEnabled(boolean z) {
    }

    public AMapOptions tiltGesturesEnabled(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public AMapOptions zOrderOnTop(boolean z) {
        this.g = z;
        return this;
    }

    public AMapOptions zoomControlsEnabled(boolean z) {
    }

    public AMapOptions zoomGesturesEnabled(boolean z) {
    }
}

