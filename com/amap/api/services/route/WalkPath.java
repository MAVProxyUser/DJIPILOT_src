package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class WalkPath extends Path implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List a;

    static {
    }

    public WalkPath() {
    }

    public WalkPath(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
    }

    public List getSteps() {
    }

    public void setSteps(List list0) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.WalkPath.1 implements Parcelable.Creator {
        public WalkPath a(Parcel parcel0) {
        }

        public WalkPath[] a(int v) {
            return null;
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

