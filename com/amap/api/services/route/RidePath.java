package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class RidePath extends Path implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List a;

    static {
    }

    public RidePath() {
    }

    public RidePath(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List getSteps() {
    }

    public void setSteps(List list0) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RidePath.1 implements Parcelable.Creator {
        public RidePath a(Parcel parcel0) {
            return new RidePath(parcel0);
        }

        public RidePath[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return null;
        }
    }

}

