package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.a.j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.IRouteSearch;
import java.util.ArrayList;
import java.util.List;

public class RouteSearch {
    public static class BusRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private int b;
        private String c;
        private String d;
        private int e;

        static {
        }

        public BusRouteQuery() {
        }

        public BusRouteQuery(Parcel parcel0) {
            this.a = (FromAndTo)parcel0.readParcelable(FromAndTo.class.getClassLoader());
            this.b = parcel0.readInt();
            this.c = parcel0.readString();
            this.e = parcel0.readInt();
            this.d = parcel0.readString();
        }

        public BusRouteQuery(FromAndTo routeSearch$FromAndTo0, int v, String s, int v1) {
        }

        public BusRouteQuery clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getCity() {
        }

        public String getCityd() {
        }

        public FromAndTo getFromAndTo() {
        }

        public int getMode() {
        }

        public int getNightFlag() {
        }

        @Override
        public int hashCode() {
        }

        public void setCityd(String s) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.BusRouteQuery.1 implements Parcelable.Creator {
            public BusRouteQuery a(Parcel parcel0) {
                return new BusRouteQuery(parcel0);
            }

            public BusRouteQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class DrivePlanQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private String b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;

        static {
        }

        public DrivePlanQuery() {
        }

        protected DrivePlanQuery(Parcel parcel0) {
        }

        public DrivePlanQuery(FromAndTo routeSearch$FromAndTo0, int v, int v1, int v2) {
            this.c = 1;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0x30;
            this.a = routeSearch$FromAndTo0;
            this.e = v;
            this.f = v1;
            this.g = v2;
        }

        public DrivePlanQuery clone() {
            try {
                super.clone();
            }
            catch(CloneNotSupportedException cloneNotSupportedException0) {
                j.a(cloneNotSupportedException0, "RouteSearch", "DriveRouteQueryclone");
            }
            DrivePlanQuery routeSearch$DrivePlanQuery0 = new DrivePlanQuery(this.a, this.e, this.f, this.g);
            routeSearch$DrivePlanQuery0.setDestParentPoiID(this.b);
            routeSearch$DrivePlanQuery0.setMode(this.c);
            routeSearch$DrivePlanQuery0.setCarType(this.d);
            return routeSearch$DrivePlanQuery0;
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getCarType() {
            return this.d;
        }

        public int getCount() {
        }

        public String getDestParentPoiID() {
            return this.b;
        }

        public int getFirstTime() {
        }

        public FromAndTo getFromAndTo() {
        }

        public int getInterval() {
        }

        public int getMode() {
            return this.c;
        }

        @Override
        public int hashCode() {
        }

        public void setCarType(int v) {
        }

        public void setDestParentPoiID(String s) {
        }

        public void setMode(int v) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.DrivePlanQuery.1 implements Parcelable.Creator {
            public DrivePlanQuery a(Parcel parcel0) {
                return new DrivePlanQuery(parcel0);
            }

            public DrivePlanQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class DriveRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private int b;
        private List c;
        private List d;
        private String e;
        private boolean f;
        private int g;

        static {
        }

        public DriveRouteQuery() {
        }

        public DriveRouteQuery(Parcel parcel0) {
            boolean z = true;
            this.f = true;
            this.g = 0;
            this.a = (FromAndTo)parcel0.readParcelable(FromAndTo.class.getClassLoader());
            this.b = parcel0.readInt();
            this.c = parcel0.createTypedArrayList(LatLonPoint.CREATOR);
            int v = parcel0.readInt();
            this.d = v == 0 ? null : new ArrayList();
            for(int v1 = 0; v1 < v; ++v1) {
                this.d.add(parcel0.createTypedArrayList(LatLonPoint.CREATOR));
            }
            this.e = parcel0.readString();
            if(parcel0.readInt() != 1) {
                z = false;
            }
            this.f = z;
            this.g = parcel0.readInt();
        }

        public DriveRouteQuery(FromAndTo routeSearch$FromAndTo0, int v, List list0, List list1, String s) {
        }

        public DriveRouteQuery clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getAvoidRoad() {
        }

        public List getAvoidpolygons() {
        }

        public String getAvoidpolygonsStr() {
        }

        public int getCarType() {
        }

        public FromAndTo getFromAndTo() {
        }

        public int getMode() {
        }

        public List getPassedByPoints() {
        }

        public String getPassedPointStr() {
        }

        public boolean hasAvoidRoad() {
        }

        public boolean hasAvoidpolygons() {
        }

        public boolean hasPassPoint() {
        }

        @Override
        public int hashCode() {
        }

        public boolean isUseFerry() {
        }

        public void setCarType(int v) {
        }

        public void setUseFerry(boolean z) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.DriveRouteQuery.1 implements Parcelable.Creator {
            public DriveRouteQuery a(Parcel parcel0) {
                return new DriveRouteQuery(parcel0);
            }

            public DriveRouteQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.a(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.a(v);
            }
        }

    }

    public static class FromAndTo implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private LatLonPoint a;
        private LatLonPoint b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;

        static {
        }

        public FromAndTo() {
        }

        public FromAndTo(Parcel parcel0) {
            this.a = (LatLonPoint)parcel0.readParcelable(LatLonPoint.class.getClassLoader());
            this.b = (LatLonPoint)parcel0.readParcelable(LatLonPoint.class.getClassLoader());
            this.c = parcel0.readString();
            this.d = parcel0.readString();
            this.e = parcel0.readString();
            this.f = parcel0.readString();
        }

        public FromAndTo(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
        }

        public FromAndTo clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getDestinationPoiID() {
        }

        public String getDestinationType() {
        }

        public LatLonPoint getFrom() {
        }

        public String getOriginType() {
        }

        public String getPlateNumber() {
        }

        public String getPlateProvince() {
        }

        public String getStartPoiID() {
        }

        public LatLonPoint getTo() {
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.d == null ? 0 : this.d.hashCode();
            int v2 = this.a == null ? 0 : this.a.hashCode();
            int v3 = this.c == null ? 0 : this.c.hashCode();
            int v4 = this.b == null ? 0 : this.b.hashCode();
            int v5 = this.e == null ? 0 : this.e.hashCode();
            String s = this.f;
            if(s != null) {
                v = s.hashCode();
            }
            return (((((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v;
        }

        public void setDestinationPoiID(String s) {
        }

        public void setDestinationType(String s) {
        }

        public void setOriginType(String s) {
            this.e = s;
        }

        public void setPlateNumber(String s) {
        }

        public void setPlateProvince(String s) {
        }

        public void setStartPoiID(String s) {
            this.c = s;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.FromAndTo.1 implements Parcelable.Creator {
            public FromAndTo a(Parcel parcel0) {
            }

            public FromAndTo[] a(int v) {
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

    public interface OnRoutePlanSearchListener {
        void onDriveRoutePlanSearched(DriveRoutePlanResult arg1, int arg2);
    }

    public interface OnRouteSearchListener {
        void onBusRouteSearched(BusRouteResult arg1, int arg2);

        void onDriveRouteSearched(DriveRouteResult arg1, int arg2);

        void onRideRouteSearched(RideRouteResult arg1, int arg2);

        void onWalkRouteSearched(WalkRouteResult arg1, int arg2);
    }

    public interface OnTruckRouteSearchListener {
        void onTruckRouteSearched(TruckRouteRestult arg1, int arg2);
    }

    public static class RideRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private int b;

        static {
        }

        public RideRouteQuery() {
        }

        public RideRouteQuery(Parcel parcel0) {
            this.a = (FromAndTo)parcel0.readParcelable(FromAndTo.class.getClassLoader());
            this.b = parcel0.readInt();
        }

        public RideRouteQuery(FromAndTo routeSearch$FromAndTo0) {
        }

        public RideRouteQuery(FromAndTo routeSearch$FromAndTo0, int v) {
        }

        public RideRouteQuery clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public FromAndTo getFromAndTo() {
        }

        public int getMode() {
        }

        @Override
        public int hashCode() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeParcelable(this.a, v);
            parcel0.writeInt(this.b);
        }

        final class com.amap.api.services.route.RouteSearch.RideRouteQuery.1 implements Parcelable.Creator {
            public RideRouteQuery a(Parcel parcel0) {
            }

            public RideRouteQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class TruckRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private int b;
        private int c;
        private List d;
        private float e;
        private float f;
        private float g;
        private float h;
        private float i;

        static {
        }

        protected TruckRouteQuery(Parcel parcel0) {
        }

        public TruckRouteQuery(FromAndTo routeSearch$FromAndTo0, int v, List list0, int v1) {
        }

        public TruckRouteQuery clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        public FromAndTo getFromAndTo() {
            return this.a;
        }

        public int getMode() {
        }

        public String getPassedPointStr() {
            StringBuffer stringBuffer0 = new StringBuffer();
            if(this.d != null && this.d.size() != 0) {
                for(int v = 0; v < this.d.size(); ++v) {
                    LatLonPoint latLonPoint0 = (LatLonPoint)this.d.get(v);
                    stringBuffer0.append(latLonPoint0.getLongitude());
                    stringBuffer0.append(",");
                    stringBuffer0.append(latLonPoint0.getLatitude());
                    if(v < this.d.size() - 1) {
                        stringBuffer0.append(";");
                    }
                }
                return stringBuffer0.toString();
            }
            return null;
        }

        public float getTruckAxis() {
        }

        public float getTruckHeight() {
        }

        public float getTruckLoad() {
        }

        public int getTruckSize() {
            return this.b;
        }

        public float getTruckWeight() {
        }

        public float getTruckWidth() {
        }

        public boolean hasPassPoint() {
            return !j.a(this.getPassedPointStr());
        }

        public void setMode(int v) {
            this.c = v;
        }

        public void setTruckAxis(float f) {
        }

        public void setTruckHeight(float f) {
        }

        public void setTruckLoad(float f) {
            this.g = f;
        }

        public void setTruckSize(int v) {
            this.b = v;
        }

        public void setTruckWeight(float f) {
            this.h = f;
        }

        public void setTruckWidth(float f) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.TruckRouteQuery.1 implements Parcelable.Creator {
            public TruckRouteQuery a(Parcel parcel0) {
            }

            public TruckRouteQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class WalkRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private FromAndTo a;
        private int b;

        static {
        }

        public WalkRouteQuery() {
        }

        public WalkRouteQuery(Parcel parcel0) {
        }

        public WalkRouteQuery(FromAndTo routeSearch$FromAndTo0) {
        }

        public WalkRouteQuery(FromAndTo routeSearch$FromAndTo0, int v) {
        }

        static FromAndTo a(WalkRouteQuery routeSearch$WalkRouteQuery0) {
            return routeSearch$WalkRouteQuery0.a;
        }

        static int b(WalkRouteQuery routeSearch$WalkRouteQuery0) {
        }

        public WalkRouteQuery clone() {
            try {
                super.clone();
                return new WalkRouteQuery(this.a);
            }
            catch(CloneNotSupportedException cloneNotSupportedException0) {
                j.a(cloneNotSupportedException0, "RouteSearch", "WalkRouteQueryclone");
                return new WalkRouteQuery(this.a);
            }
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public FromAndTo getFromAndTo() {
        }

        public int getMode() {
        }

        @Override
        public int hashCode() {
            return this.a == null ? 961 + this.b : (this.a.hashCode() + 0x1F) * 0x1F + this.b;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.amap.api.services.route.RouteSearch.WalkRouteQuery.1 implements Parcelable.Creator {
            public WalkRouteQuery a(Parcel parcel0) {
            }

            public WalkRouteQuery[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static final int BUS_COMFORTABLE;
    public static final int BUS_DEFAULT;
    public static final int BUS_LEASE_CHANGE;
    public static final int BUS_LEASE_WALK;
    public static final int BUS_NO_SUBWAY;
    public static final int BUS_SAVE_MONEY;
    public static final int BusComfortable;
    public static final int BusDefault;
    public static final int BusLeaseChange;
    public static final int BusLeaseWalk;
    public static final int BusNoSubway;
    public static final int BusSaveMoney;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_CHOICE_HIGHWAY;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_FASTEST_SAVE_MONEY;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_NO_HIGHWAY;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_SAVE_MONEY;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_SAVE_MONEY_NO_HIGHWAY;
    public static final int DRIVEING_PLAN_CHOICE_HIGHWAY;
    public static final int DRIVEING_PLAN_DEFAULT;
    public static final int DRIVEING_PLAN_FASTEST_SHORTEST;
    public static final int DRIVEING_PLAN_NO_HIGHWAY;
    public static final int DRIVEING_PLAN_SAVE_MONEY;
    public static final int DRIVEING_PLAN_SAVE_MONEY_NO_HIGHWAY;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_NO_HIGHWAY;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_NO_HIGHWAY_SAVE_MONEY;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_SAVE_MONEY;
    public static final int DRIVING_MULTI_CHOICE_HIGHWAY;
    public static final int DRIVING_MULTI_CHOICE_HIGHWAY_AVOID_CONGESTION;
    public static final int DRIVING_MULTI_CHOICE_NO_HIGHWAY;
    public static final int DRIVING_MULTI_CHOICE_SAVE_MONEY;
    public static final int DRIVING_MULTI_CHOICE_SAVE_MONEY_NO_HIGHWAY;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SAVE_MONEY_SHORTEST;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SHORTEST;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SHORTEST_AVOID_CONGESTION;
    public static final int DRIVING_NORMAL_CAR;
    public static final int DRIVING_PLUGIN_HYBRID_CAR;
    public static final int DRIVING_PURE_ELECTRIC_VEHICLE;
    public static final int DRIVING_SINGLE_AVOID_CONGESTION;
    public static final int DRIVING_SINGLE_DEFAULT;
    public static final int DRIVING_SINGLE_NO_EXPRESSWAYS;
    public static final int DRIVING_SINGLE_NO_HIGHWAY;
    public static final int DRIVING_SINGLE_NO_HIGHWAY_SAVE_MONEY;
    public static final int DRIVING_SINGLE_NO_HIGHWAY_SAVE_MONEY_AVOID_CONGESTION;
    public static final int DRIVING_SINGLE_SAVE_MONEY;
    public static final int DRIVING_SINGLE_SAVE_MONEY_AVOID_CONGESTION;
    public static final int DRIVING_SINGLE_SHORTEST;
    public static final int DrivingAvoidCongestion;
    public static final int DrivingDefault;
    public static final int DrivingMultiStrategy;
    public static final int DrivingNoExpressways;
    public static final int DrivingNoHighAvoidCongestionSaveMoney;
    public static final int DrivingNoHighWay;
    public static final int DrivingNoHighWaySaveMoney;
    public static final int DrivingSaveMoney;
    public static final int DrivingSaveMoneyAvoidCongestion;
    public static final int DrivingShortDistance;
    public static final int RIDING_DEFAULT;
    public static final int RIDING_FAST;
    public static final int RIDING_RECOMMEND;
    public static final int RidingDefault;
    public static final int RidingFast;
    public static final int RidingRecommend;
    public static final int TRUCK_AVOID_CONGESTION;
    public static final int TRUCK_AVOID_CONGESTION_CHOICE_HIGHWAY;
    public static final int TRUCK_AVOID_CONGESTION_NO_HIGHWAY;
    public static final int TRUCK_AVOID_CONGESTION__SAVE_MONEY;
    public static final int TRUCK_AVOID_CONGESTION__SAVE_MONEY_NO_HIGHWAY;
    public static final int TRUCK_CHOICE_HIGHWAY;
    public static final int TRUCK_NO_HIGHWAY;
    public static final int TRUCK_SAVE_MONEY;
    public static final int TRUCK_SAVE_MONEY_NO_HIGHWAY;
    public static final int TRUCK_SIZE_HEAVY;
    public static final int TRUCK_SIZE_LIGHT;
    public static final int TRUCK_SIZE_MEDIUM;
    public static final int TRUCK_SIZE_MINI;
    public static final int WALK_DEFAULT;
    public static final int WALK_MULTI_PATH;
    public static final int WalkDefault;
    public static final int WalkMultipath;
    private IRouteSearch a;

    public RouteSearch(Context context0) {
    }

    public BusRouteResult calculateBusRoute(BusRouteQuery routeSearch$BusRouteQuery0) throws AMapException {
    }

    public void calculateBusRouteAsyn(BusRouteQuery routeSearch$BusRouteQuery0) {
    }

    public DriveRoutePlanResult calculateDrivePlan(DrivePlanQuery routeSearch$DrivePlanQuery0) throws AMapException {
        return this.a == null ? null : this.a.calculateDrivePlan(routeSearch$DrivePlanQuery0);
    }

    public void calculateDrivePlanAsyn(DrivePlanQuery routeSearch$DrivePlanQuery0) {
    }

    public DriveRouteResult calculateDriveRoute(DriveRouteQuery routeSearch$DriveRouteQuery0) throws AMapException {
    }

    public void calculateDriveRouteAsyn(DriveRouteQuery routeSearch$DriveRouteQuery0) {
    }

    public RideRouteResult calculateRideRoute(RideRouteQuery routeSearch$RideRouteQuery0) throws AMapException {
    }

    public void calculateRideRouteAsyn(RideRouteQuery routeSearch$RideRouteQuery0) {
    }

    public TruckRouteRestult calculateTruckRoute(TruckRouteQuery routeSearch$TruckRouteQuery0) throws AMapException {
        return this.a == null ? null : this.a.calculateTruckRoute(routeSearch$TruckRouteQuery0);
    }

    public void calculateTruckRouteAsyn(TruckRouteQuery routeSearch$TruckRouteQuery0) {
    }

    public WalkRouteResult calculateWalkRoute(WalkRouteQuery routeSearch$WalkRouteQuery0) throws AMapException {
    }

    public void calculateWalkRouteAsyn(WalkRouteQuery routeSearch$WalkRouteQuery0) {
    }

    public void setOnRoutePlanSearchListener(OnRoutePlanSearchListener routeSearch$OnRoutePlanSearchListener0) {
    }

    public void setOnTruckRouteSearchListener(OnTruckRouteSearchListener routeSearch$OnTruckRouteSearchListener0) {
    }

    public void setRouteSearchListener(OnRouteSearchListener routeSearch$OnRouteSearchListener0) {
    }
}

