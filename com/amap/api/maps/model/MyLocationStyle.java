package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public class MyLocationStyle implements Parcelable {
    public static final MyLocationStyleCreator CREATOR;
    public static final String ERROR_CODE;
    public static final String ERROR_INFO;
    public static final String LOCATION_TYPE;
    public static final int LOCATION_TYPE_FOLLOW;
    public static final int LOCATION_TYPE_FOLLOW_NO_CENTER;
    public static final int LOCATION_TYPE_LOCATE;
    public static final int LOCATION_TYPE_LOCATION_ROTATE;
    public static final int LOCATION_TYPE_LOCATION_ROTATE_NO_CENTER;
    public static final int LOCATION_TYPE_MAP_ROTATE;
    public static final int LOCATION_TYPE_MAP_ROTATE_NO_CENTER;
    public static final int LOCATION_TYPE_SHOW;
    private long interval;
    private float mAnchorU;
    private float mAnchorV;
    private int mLocationType;
    private BitmapDescriptor mMyLocationIcon;
    private int mRadiusFillColor;
    private int mStrokeColor;
    private float mStrokeWidth;
    private boolean myLocationVisible;

    static {
        MyLocationStyle.CREATOR = new MyLocationStyleCreator();
    }

    public MyLocationStyle anchor(float f, float f1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getAnchorU() {
    }

    public float getAnchorV() {
    }

    public long getInterval() {
        return this.interval;
    }

    public BitmapDescriptor getMyLocationIcon() {
    }

    public int getMyLocationType() {
    }

    public int getRadiusFillColor() {
    }

    public int getStrokeColor() {
    }

    public float getStrokeWidth() {
    }

    public MyLocationStyle interval(long v) {
    }

    public boolean isMyLocationShowing() {
    }

    public MyLocationStyle myLocationIcon(BitmapDescriptor bitmapDescriptor0) {
    }

    public MyLocationStyle myLocationType(int v) {
    }

    public MyLocationStyle radiusFillColor(int v) {
    }

    public MyLocationStyle showMyLocation(boolean z) {
    }

    public MyLocationStyle strokeColor(int v) {
    }

    public MyLocationStyle strokeWidth(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

