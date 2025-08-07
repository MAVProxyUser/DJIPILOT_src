package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DriveRoutePlanResult extends RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List a;
    private List b;
    private DrivePlanQuery c;

    static {
    }

    public DriveRoutePlanResult() {
    }

    public DriveRoutePlanResult(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public int describeContents() {
    }

    public List getPaths() {
    }

    public List getTimeInfos() {
        return this.b;
    }

    public void setDrivePlanQuery(DrivePlanQuery routeSearch$DrivePlanQuery0) {
        this.c = routeSearch$DrivePlanQuery0;
        FromAndTo routeSearch$FromAndTo0 = this.c.getFromAndTo();
        if(routeSearch$FromAndTo0 != null) {
            this.setStartPos(routeSearch$FromAndTo0.getFrom());
            this.setTargetPos(routeSearch$FromAndTo0.getTo());
        }
    }

    public void setPaths(List list0) {
    }

    public void setTimeInfos(List list0) {
    }

    @Override  // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.DriveRoutePlanResult.1 implements Parcelable.Creator {
        public DriveRoutePlanResult a(Parcel parcel0) {
        }

        public DriveRoutePlanResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

