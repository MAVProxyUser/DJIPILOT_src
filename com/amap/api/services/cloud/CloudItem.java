package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.HashMap;
import java.util.List;

public class CloudItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private int b;
    private String c;
    private String d;
    private HashMap e;
    private List f;
    protected final LatLonPoint mPoint;
    protected final String mSnippet;
    protected final String mTitle;

    static {
    }

    protected CloudItem(Parcel parcel0) {
    }

    public CloudItem(String s, LatLonPoint latLonPoint0, String s1, String s2) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List getCloudImage() {
    }

    public String getCreatetime() {
    }

    public HashMap getCustomfield() {
    }

    public int getDistance() {
    }

    public String getID() {
        return this.a;
    }

    public LatLonPoint getLatLonPoint() {
    }

    public String getSnippet() {
    }

    public String getTitle() {
    }

    public String getUpdatetime() {
        return this.d;
    }

    @Override
    public int hashCode() {
    }

    public void setCreatetime(String s) {
    }

    public void setCustomfield(HashMap hashMap0) {
    }

    public void setDistance(int v) {
        this.b = v;
    }

    public void setUpdatetime(String s) {
    }

    public void setmCloudImage(List list0) {
        this.f = list0;
    }

    @Override
    public String toString() {
        return this.mTitle;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.cloud.CloudItem.1 implements Parcelable.Creator {
        public CloudItem a(Parcel parcel0) {
        }

        public CloudItem[] a(int v) {
            return new CloudItem[v];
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

