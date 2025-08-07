package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

public class TruckRouteRestult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private TruckRouteQuery a;
    private List b;
    private LatLonPoint c;
    private LatLonPoint d;

    static {
    }

    public TruckRouteRestult() {
    }

    protected TruckRouteRestult(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public List getPaths() {
        return this.b;
    }

    public LatLonPoint getStartPos() {
    }

    public LatLonPoint getTargetPos() {
    }

    public TruckRouteQuery getTruckQuery() {
        return this.a;
    }

    public void setPaths(List list0) {
    }

    public void setStartPos(LatLonPoint latLonPoint0) {
    }

    public void setTargetPos(LatLonPoint latLonPoint0) {
        this.d = latLonPoint0;
    }

    public void setTruckQuery(TruckRouteQuery routeSearch$TruckRouteQuery0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.TruckRouteRestult.1 implements Parcelable.Creator {
        public TruckRouteRestult a(Parcel parcel0) {
            return new TruckRouteRestult(parcel0);
        }

        public TruckRouteRestult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

