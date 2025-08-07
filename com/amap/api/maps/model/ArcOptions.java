package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public final class ArcOptions extends BaseOptions implements Parcelable {
    public static final ArcOptionsCreator CREATOR;
    String a;
    private LatLng endpoint;
    private boolean isVisible;
    private LatLng passedpoint;
    private LatLng startpoint;
    private int strokeColor;
    private float strokeWidth;
    private final String type;
    private float zIndex;

    static {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLng getEnd() {
    }

    public LatLng getPassed() {
    }

    public LatLng getStart() {
    }

    public int getStrokeColor() {
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
    }

    public boolean isVisible() {
    }

    public ArcOptions point(LatLng latLng0, LatLng latLng1, LatLng latLng2) {
    }

    public ArcOptions strokeColor(int v) {
    }

    public ArcOptions strokeWidth(float f) {
    }

    public ArcOptions visible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public ArcOptions zIndex(float f) {
    }
}

