package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class PolygonOptions extends BaseOptions implements Parcelable {
    public static final PolygonOptionsCreator CREATOR;
    String a;
    private int fillColor;
    private List holeOptions;
    private boolean isHoleOptionsUpdated;
    private boolean isPointsUpdated;
    private boolean isUsePolylineStroke;
    private boolean isVisible;
    private LineJoinType lineJoinType;
    private int nLineCapType;
    private int nLineJoinType;
    private double[] pointList;
    private final List points;
    private int strokeColor;
    private float strokeWidth;
    private final String type;
    private float zIndex;

    static {
    }

    public PolygonOptions add(LatLng latLng0) {
    }

    public PolygonOptions add(LatLng[] arr_latLng) {
    }

    public PolygonOptions addAll(Iterable iterable0) {
        if(iterable0 != null) {
            try {
                for(Object object0: iterable0) {
                    this.points.add(((LatLng)object0));
                }
                this.isPointsUpdated = true;
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
            return this;
        }
        return this;
    }

    public PolygonOptions addHoles(Iterable iterable0) {
    }

    public PolygonOptions addHoles(BaseHoleOptions[] arr_baseHoleOptions) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PolygonOptions fillColor(int v) {
    }

    public int getFillColor() {
    }

    public List getHoleOptions() {
    }

    public LineJoinType getLineJoinType() {
    }

    public List getPoints() {
    }

    public int getStrokeColor() {
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
    }

    public boolean isUsePolylineStroke() {
    }

    public boolean isVisible() {
    }

    public PolygonOptions lineJoinType(LineJoinType aMapPara$LineJoinType0) {
    }

    public void setHoleOptions(List list0) {
    }

    public void setPoints(List list0) {
    }

    public PolygonOptions strokeColor(int v) {
    }

    public PolygonOptions strokeWidth(float f) {
    }

    public PolygonOptions usePolylineStroke(boolean z) {
        this.isUsePolylineStroke = z;
        return this;
    }

    public PolygonOptions visible(boolean z) {
        this.isVisible = z;
        return this;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public PolygonOptions zIndex(float f) {
    }
}

