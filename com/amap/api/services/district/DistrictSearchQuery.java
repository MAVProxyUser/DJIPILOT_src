package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class DistrictSearchQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator CREATOR;
    public static final String KEYWORDS_BUSINESS;
    public static final String KEYWORDS_CITY;
    public static final String KEYWORDS_COUNTRY;
    public static final String KEYWORDS_DISTRICT;
    public static final String KEYWORDS_PROVINCE;
    private int a;
    private int b;
    private String c;
    private String d;
    private boolean e;
    private boolean f;
    private boolean g;
    private int h;

    static {
    }

    public DistrictSearchQuery() {
    }

    public DistrictSearchQuery(String s, String s1, int v) {
    }

    public DistrictSearchQuery(String s, String s1, int v, boolean z, int v1) {
    }

    public boolean checkKeyWords() {
    }

    public boolean checkLevels() {
    }

    public DistrictSearchQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeywords() {
    }

    public String getKeywordsLevel() {
    }

    public int getPageNum() {
        return this.a >= 1 ? this.a : 1;
    }

    public int getPageSize() {
    }

    public int getSubDistrict() {
        return this.h;
    }

    @Override
    public int hashCode() {
    }

    public boolean isShowBoundary() {
        return this.g;
    }

    public boolean isShowBusinessArea() {
        return this.f;
    }

    public boolean isShowChild() {
    }

    public void setKeywords(String s) {
        this.c = s;
    }

    public void setKeywordsLevel(String s) {
    }

    public void setPageNum(int v) {
    }

    public void setPageSize(int v) {
    }

    public void setShowBoundary(boolean z) {
    }

    public void setShowBusinessArea(boolean z) {
    }

    public void setShowChild(boolean z) {
        this.e = z;
    }

    public void setSubDistrict(int v) {
        this.h = v;
    }

    public boolean weakEquals(DistrictSearchQuery districtSearchQuery0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.district.DistrictSearchQuery.1 implements Parcelable.Creator {
        public DistrictSearchQuery a(Parcel parcel0) {
            DistrictSearchQuery districtSearchQuery0 = new DistrictSearchQuery();
            districtSearchQuery0.setKeywords(parcel0.readString());
            districtSearchQuery0.setKeywordsLevel(parcel0.readString());
            districtSearchQuery0.setPageNum(parcel0.readInt());
            districtSearchQuery0.setPageSize(parcel0.readInt());
            boolean z = false;
            districtSearchQuery0.setShowChild(parcel0.readByte() == 1);
            districtSearchQuery0.setShowBoundary(parcel0.readByte() == 1);
            if(parcel0.readByte() == 1) {
                z = true;
            }
            districtSearchQuery0.setShowBusinessArea(z);
            districtSearchQuery0.setSubDistrict(parcel0.readInt());
            return districtSearchQuery0;
        }

        public DistrictSearchQuery[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

