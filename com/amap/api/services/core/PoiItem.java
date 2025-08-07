package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import java.util.ArrayList;
import java.util.List;

public class PoiItem implements Parcelable {
    private String A;
    private String B;
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;
    private final LatLonPoint g;
    private final String h;
    private final String i;
    private LatLonPoint j;
    private LatLonPoint k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private boolean s;
    private IndoorData t;
    private String u;
    private String v;
    private String w;
    private List x;
    private List y;
    private PoiItemExtension z;

    static {
    }

    protected PoiItem(Parcel parcel0) {
        this.e = "";
        this.f = -1;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.a = parcel0.readString();
        this.c = parcel0.readString();
        this.b = parcel0.readString();
        this.e = parcel0.readString();
        this.f = parcel0.readInt();
        this.g = (LatLonPoint)parcel0.readValue(LatLonPoint.class.getClassLoader());
        this.h = parcel0.readString();
        this.i = parcel0.readString();
        this.d = parcel0.readString();
        this.j = (LatLonPoint)parcel0.readValue(LatLonPoint.class.getClassLoader());
        this.k = (LatLonPoint)parcel0.readValue(LatLonPoint.class.getClassLoader());
        this.l = parcel0.readString();
        this.m = parcel0.readString();
        this.n = parcel0.readString();
        boolean[] arr_z = new boolean[1];
        parcel0.readBooleanArray(arr_z);
        this.s = arr_z[0];
        this.o = parcel0.readString();
        this.p = parcel0.readString();
        this.q = parcel0.readString();
        this.r = parcel0.readString();
        this.u = parcel0.readString();
        this.v = parcel0.readString();
        this.w = parcel0.readString();
        this.x = parcel0.readArrayList(SubPoiItem.class.getClassLoader());
        this.t = (IndoorData)parcel0.readValue(IndoorData.class.getClassLoader());
        this.y = parcel0.createTypedArrayList(Photo.CREATOR);
        this.z = (PoiItemExtension)parcel0.readParcelable(PoiItemExtension.class.getClassLoader());
        this.A = parcel0.readString();
        this.B = parcel0.readString();
    }

    public PoiItem(String s, LatLonPoint latLonPoint0, String s1, String s2) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(this.getClass() != object0.getClass()) {
            return false;
        }
        String s = this.a;
        return s == null ? ((PoiItem)object0).a == null : s.equals(((PoiItem)object0).a);
    }

    public String getAdCode() {
    }

    public String getAdName() {
    }

    public String getBusinessArea() {
    }

    public String getCityCode() {
    }

    public String getCityName() {
    }

    public String getDirection() {
    }

    public int getDistance() {
        return this.f;
    }

    public String getEmail() {
        return this.n;
    }

    public LatLonPoint getEnter() {
    }

    public LatLonPoint getExit() {
    }

    public IndoorData getIndoorData() {
    }

    public LatLonPoint getLatLonPoint() {
    }

    public String getParkingType() {
    }

    public List getPhotos() {
    }

    public PoiItemExtension getPoiExtension() {
    }

    public String getPoiId() {
        return this.a;
    }

    public String getPostcode() {
        return this.m;
    }

    public String getProvinceCode() {
    }

    public String getProvinceName() {
    }

    public String getShopID() {
    }

    public String getSnippet() {
    }

    public List getSubPois() {
    }

    public String getTel() {
    }

    public String getTitle() {
    }

    public String getTypeCode() {
    }

    public String getTypeDes() {
        return this.e;
    }

    public String getWebsite() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isIndoorMap() {
    }

    public void setAdCode(String s) {
    }

    public void setAdName(String s) {
    }

    public void setBusinessArea(String s) {
    }

    public void setCityCode(String s) {
    }

    public void setCityName(String s) {
        this.q = s;
    }

    public void setDirection(String s) {
    }

    public void setDistance(int v) {
    }

    public void setEmail(String s) {
        this.n = s;
    }

    public void setEnter(LatLonPoint latLonPoint0) {
    }

    public void setExit(LatLonPoint latLonPoint0) {
    }

    public void setIndoorDate(IndoorData indoorData0) {
    }

    public void setIndoorMap(boolean z) {
    }

    public void setParkingType(String s) {
    }

    public void setPhotos(List list0) {
    }

    public void setPoiExtension(PoiItemExtension poiItemExtension0) {
    }

    public void setPostcode(String s) {
    }

    public void setProvinceCode(String s) {
    }

    public void setProvinceName(String s) {
    }

    public void setShopID(String s) {
    }

    public void setSubPois(List list0) {
    }

    public void setTel(String s) {
        this.b = s;
    }

    public void setTypeCode(String s) {
    }

    public void setTypeDes(String s) {
    }

    public void setWebsite(String s) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.core.PoiItem.1 implements Parcelable.Creator {
        public PoiItem a(Parcel parcel0) {
        }

        public PoiItem[] a(int v) {
            return new PoiItem[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

