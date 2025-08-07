package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class NavigateArrowOptions extends BaseOptions implements Parcelable {
    public static final NavigateArrowOptionsCreator CREATOR;
    String a;
    private int arrowLineInnerResId;
    private int arrowLineOuterResId;
    private int arrowLineShadowResId;
    private boolean is3DModel;
    private boolean isVisible;
    private final List points;
    private int sideColor;
    private int topColor;
    private final String type;
    private float width;
    private float zIndex;

    static {
    }

    public NavigateArrowOptions add(LatLng latLng0) {
    }

    public NavigateArrowOptions add(LatLng[] arr_latLng) {
    }

    public NavigateArrowOptions addAll(Iterable iterable0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List getPoints() {
    }

    public int getSideColor() {
    }

    public int getTopColor() {
        return this.topColor;
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    public boolean is3DModel() {
    }

    public boolean isVisible() {
    }

    public NavigateArrowOptions set3DModel(boolean z) {
    }

    public void setPoints(List list0) {
        if(list0 != null) {
            List list1 = this.points;
            if(list1 != list0) {
                try {
                    list1.clear();
                    this.points.addAll(list0);
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
                return;
            }
        }
    }

    public NavigateArrowOptions sideColor(int v) {
    }

    public NavigateArrowOptions topColor(int v) {
    }

    public NavigateArrowOptions visible(boolean z) {
    }

    public NavigateArrowOptions width(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public NavigateArrowOptions zIndex(float f) {
        this.zIndex = f;
        return this;
    }
}

