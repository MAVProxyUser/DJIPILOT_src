package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public final class RegeocodeAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private StreetNumber h;
    private String i;
    private String j;
    private String k;
    private List l;
    private List m;
    private List n;
    private List o;
    private List p;
    private String q;

    static {
    }

    public RegeocodeAddress() {
    }

    private RegeocodeAddress(Parcel parcel0) {
    }

    RegeocodeAddress(Parcel parcel0, com.amap.api.services.geocoder.RegeocodeAddress.1 regeocodeAddress$10) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    public List getAois() {
    }

    public String getBuilding() {
    }

    public List getBusinessAreas() {
        return this.o;
    }

    public String getCity() {
    }

    public String getCityCode() {
    }

    public String getCountry() {
    }

    public List getCrossroads() {
        return this.m;
    }

    public String getDistrict() {
    }

    public String getFormatAddress() {
    }

    public String getNeighborhood() {
    }

    public List getPois() {
        return this.n;
    }

    public String getProvince() {
    }

    public List getRoads() {
    }

    public StreetNumber getStreetNumber() {
    }

    public String getTowncode() {
    }

    public String getTownship() {
        return this.e;
    }

    public void setAdCode(String s) {
    }

    public void setAois(List list0) {
    }

    public void setBuilding(String s) {
    }

    public void setBusinessAreas(List list0) {
    }

    public void setCity(String s) {
    }

    public void setCityCode(String s) {
        this.i = s;
    }

    public void setCountry(String s) {
    }

    public void setCrossroads(List list0) {
        this.m = list0;
    }

    public void setDistrict(String s) {
    }

    public void setFormatAddress(String s) {
    }

    public void setNeighborhood(String s) {
    }

    public void setPois(List list0) {
    }

    public void setProvince(String s) {
    }

    public void setRoads(List list0) {
        this.l = list0;
    }

    public void setStreetNumber(StreetNumber streetNumber0) {
    }

    public void setTowncode(String s) {
    }

    public void setTownship(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.geocoder.RegeocodeAddress.1 implements Parcelable.Creator {
        public RegeocodeAddress a(Parcel parcel0) {
        }

        public RegeocodeAddress[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

