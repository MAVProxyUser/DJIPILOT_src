package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class DistrictItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private LatLonPoint d;
    private String e;
    private List f;
    private String[] g;

    static {
    }

    public DistrictItem() {
        this.f = new ArrayList();
        this.g = new String[0];
    }

    public DistrictItem(Parcel parcel0) {
    }

    public DistrictItem(String s, String s1, String s2, LatLonPoint latLonPoint0, String s3) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String[] districtBoundary() {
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
        String s = this.b;
        if(s == null) {
            if(((DistrictItem)object0).b != null) {
                return false;
            }
        }
        else if(!s.equals(((DistrictItem)object0).b)) {
            return false;
        }
        LatLonPoint latLonPoint0 = this.d;
        if(latLonPoint0 == null) {
            if(((DistrictItem)object0).d != null) {
                return false;
            }
        }
        else if(!latLonPoint0.equals(((DistrictItem)object0).d)) {
            return false;
        }
        String s1 = this.a;
        if(s1 == null) {
            if(((DistrictItem)object0).a != null) {
                return false;
            }
        }
        else if(!s1.equals(((DistrictItem)object0).a)) {
            return false;
        }
        if(!Arrays.equals(this.g, ((DistrictItem)object0).g)) {
            return false;
        }
        List list0 = this.f;
        if(list0 == null) {
            if(((DistrictItem)object0).f != null) {
                return false;
            }
        }
        else if(!list0.equals(((DistrictItem)object0).f)) {
            return false;
        }
        String s2 = this.e;
        if(s2 == null) {
            if(((DistrictItem)object0).e != null) {
                return false;
            }
        }
        else if(!s2.equals(((DistrictItem)object0).e)) {
            return false;
        }
        String s3 = this.c;
        return s3 == null ? ((DistrictItem)object0).c == null : s3.equals(((DistrictItem)object0).c);
    }

    public String getAdcode() {
    }

    public LatLonPoint getCenter() {
    }

    public String getCitycode() {
        return this.a;
    }

    public String getLevel() {
        return this.e;
    }

    public String getName() {
    }

    public List getSubDistrict() {
    }

    @Override
    public int hashCode() {
    }

    public void setAdcode(String s) {
    }

    public void setCenter(LatLonPoint latLonPoint0) {
    }

    public void setCitycode(String s) {
    }

    public void setDistrictBoundary(String[] arr_s) {
        this.g = arr_s;
    }

    public void setLevel(String s) {
    }

    public void setName(String s) {
    }

    public void setSubDistrict(ArrayList arrayList0) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.district.DistrictItem.1 implements Parcelable.Creator {
        public DistrictItem a(Parcel parcel0) {
            return new DistrictItem(parcel0);
        }

        public DistrictItem[] a(int v) {
            return new DistrictItem[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

