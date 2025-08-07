package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

public final class DistrictResult implements Parcelable {
    public Parcelable.Creator CREATOR;
    private DistrictSearchQuery a;
    private ArrayList b;
    private int c;
    private AMapException d;

    public DistrictResult() {
    }

    protected DistrictResult(Parcel parcel0) {
    }

    public DistrictResult(DistrictSearchQuery districtSearchQuery0, ArrayList arrayList0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public AMapException getAMapException() {
    }

    public ArrayList getDistrict() {
    }

    public int getPageCount() {
        return this.c;
    }

    public DistrictSearchQuery getQuery() {
    }

    @Override
    public int hashCode() {
    }

    public void setAMapException(AMapException aMapException0) {
    }

    public void setDistrict(ArrayList arrayList0) {
        this.b = arrayList0;
    }

    public void setPageCount(int v) {
    }

    public void setQuery(DistrictSearchQuery districtSearchQuery0) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    class com.amap.api.services.district.DistrictResult.1 implements Parcelable.Creator {
        final DistrictResult a;

        com.amap.api.services.district.DistrictResult.1() {
            DistrictResult.this = districtResult0;
            super();
        }

        public DistrictResult a(Parcel parcel0) {
        }

        public DistrictResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

