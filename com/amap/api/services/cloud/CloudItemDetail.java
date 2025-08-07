package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class CloudItemDetail extends CloudItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;

    static {
    }

    protected CloudItemDetail(Parcel parcel0) {
    }

    public CloudItemDetail(String s, LatLonPoint latLonPoint0, String s1, String s2) {
    }

    @Override  // com.amap.api.services.cloud.CloudItem, android.os.Parcelable
    public int describeContents() {
    }

    @Override  // com.amap.api.services.cloud.CloudItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.cloud.CloudItemDetail.1 implements Parcelable.Creator {
        com.amap.api.services.cloud.CloudItemDetail.1() {
            super();
        }

        public CloudItemDetail a(Parcel parcel0) {
            return new CloudItemDetail(parcel0);
        }

        public CloudItemDetail[] a(int v) {
            return new CloudItemDetail[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.a(v);
        }
    }

}

