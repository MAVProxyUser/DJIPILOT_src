package com.amap.api.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class GroundOverlayOptions extends BaseOptions implements Parcelable {
    private static final String CLASSNAME;
    public static final GroundOverlayOptionsCreator CREATOR;
    private final double NF_PI;
    public static final float NO_DIMENSION;
    private final double R;
    private float anchorU;
    private float anchorV;
    private float bearing;
    private BitmapDescriptor bitmapDescriptor;
    private String bitmapSymbol;
    private float height;
    private boolean isVisible;
    private LatLng latLng;
    private LatLngBounds latlngBounds;
    private final int mVersionCode;
    private LatLng northeast;
    private LatLng southwest;
    private float transparency;
    private final String type;
    private float width;
    private float zIndex;

    static {
        GroundOverlayOptions.CREATOR = new GroundOverlayOptionsCreator();
    }

    public GroundOverlayOptions() {
    }

    GroundOverlayOptions(int v, IBinder iBinder0, LatLng latLng0, float f, float f1, LatLngBounds latLngBounds0, float f2, float f3, boolean z, float f4, float f5, float f6) {
    }

    private GroundOverlayOptions a(LatLng latLng0, float f, float f1) {
    }

    private void a() {
    }

    public GroundOverlayOptions anchor(float f, float f1) {
    }

    private void b() {
    }

    public GroundOverlayOptions bearing(float f) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getAnchorU() {
    }

    public float getAnchorV() {
        return this.anchorV;
    }

    public float getBearing() {
    }

    public LatLngBounds getBounds() {
    }

    public float getHeight() {
    }

    public BitmapDescriptor getImage() {
    }

    public LatLng getLocation() {
    }

    public float getTransparency() {
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor0) {
        this.bitmapDescriptor = bitmapDescriptor0;
        BitmapDescriptor bitmapDescriptor1 = this.bitmapDescriptor;
        if(bitmapDescriptor1 != null) {
            this.bitmapSymbol = bitmapDescriptor1.getId();
        }
        return this;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public GroundOverlayOptions position(LatLng latLng0, float f) {
    }

    public GroundOverlayOptions position(LatLng latLng0, float f, float f1) {
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds0) {
    }

    public GroundOverlayOptions transparency(float f) {
    }

    public GroundOverlayOptions visible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public GroundOverlayOptions zIndex(float f) {
    }
}

