package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class PoiItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private double f;
    private double g;
    private String h;
    private String i;
    private String j;
    private String k;

    static {
    }

    public PoiItem() {
    }

    protected PoiItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAddress() {
    }

    public String getAdname() {
        return this.k;
    }

    public String getCity() {
    }

    public static Parcelable.Creator getCreator() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getPoiId() {
        return this.b;
    }

    public String getPoiName() {
    }

    public String getPoiType() {
    }

    public String getProvince() {
        return this.i;
    }

    public String getTel() {
    }

    public String getTypeCode() {
    }

    public void setAddress(String s) {
    }

    public void setAdname(String s) {
    }

    public void setCity(String s) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setPoiId(String s) {
    }

    public void setPoiName(String s) {
    }

    public void setPoiType(String s) {
    }

    public void setProvince(String s) {
    }

    public void setTel(String s) {
    }

    public void setTypeCode(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.fence.PoiItem.1 implements Parcelable.Creator {
        @Override  // android.os.Parcelable$Creator
        public final Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public final Object[] newArray(int v) {
        }
    }

}

