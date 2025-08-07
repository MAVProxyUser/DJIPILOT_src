package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private List d;

    static {
    }

    public DistrictItem() {
    }

    protected DistrictItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdcode() {
    }

    public String getCitycode() {
    }

    public static Parcelable.Creator getCreator() {
        return DistrictItem.CREATOR;
    }

    public String getDistrictName() {
    }

    public List getPolyline() {
    }

    public void setAdcode(String s) {
        this.c = s;
    }

    public void setCitycode(String s) {
        this.b = s;
    }

    public void setDistrictName(String s) {
    }

    public void setPolyline(List list0) {
        this.d = list0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeTypedList(this.d);
    }

    final class com.amap.api.fence.DistrictItem.1 implements Parcelable.Creator {
        @Override  // android.os.Parcelable$Creator
        public final Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public final Object[] newArray(int v) {
        }
    }

}

