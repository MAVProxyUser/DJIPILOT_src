package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CircleOptions extends BaseOptions implements Parcelable {
    public static final CircleOptionsCreator CREATOR;
    String a;
    private int dottedLineType;
    private int fillColor;
    private List holeOptions;
    private boolean isCenterUpdated;
    private boolean isHoleOptionsUpdated;
    private boolean isRadiusUpdated;
    private boolean isUsePolylineStroke;
    private boolean isVisible;
    private LatLng point;
    private double radius;
    private int strokeColor;
    private float strokeWidth;
    private final String type;
    private float zIndex;

    static {
    }

    public CircleOptions() {
        this.point = null;
        this.radius = 0.0;
        this.strokeWidth = 10.0f;
        this.strokeColor = 0xFF000000;
        this.fillColor = 0;
        this.zIndex = 0.0f;
        this.isVisible = true;
        this.type = "CircleOptions";
        this.isCenterUpdated = false;
        this.isRadiusUpdated = false;
        this.isHoleOptionsUpdated = false;
        this.dottedLineType = -1;
        this.isUsePolylineStroke = false;
        this.holeOptions = new ArrayList();
    }

    public CircleOptions addHoles(Iterable iterable0) {
    }

    public CircleOptions addHoles(BaseHoleOptions[] arr_baseHoleOptions) {
        if(arr_baseHoleOptions != null) {
            try {
                this.holeOptions.addAll(Arrays.asList(arr_baseHoleOptions));
                this.isHoleOptionsUpdated = true;
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
            return this;
        }
        return this;
    }

    public CircleOptions center(LatLng latLng0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public CircleOptions fillColor(int v) {
    }

    public LatLng getCenter() {
    }

    public int getFillColor() {
    }

    public List getHoleOptions() {
    }

    public double getRadius() {
    }

    public int getStrokeColor() {
    }

    public int getStrokeDottedLineType() {
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
    }

    public boolean isUsePolylineStroke() {
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public CircleOptions radius(double f) {
    }

    public CircleOptions setStrokeDottedLineType(int v) {
        this.dottedLineType = v;
        return this;
    }

    public CircleOptions strokeColor(int v) {
    }

    public CircleOptions strokeWidth(float f) {
        this.strokeWidth = f;
        return this;
    }

    public CircleOptions usePolylineStroke(boolean z) {
    }

    public CircleOptions visible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public CircleOptions zIndex(float f) {
    }
}

