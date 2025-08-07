package com.amap.api.services.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearch;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch.BusRouteQuery;
import com.amap.api.services.route.RouteSearch.DrivePlanQuery;
import com.amap.api.services.route.RouteSearch.DriveRouteQuery;
import com.amap.api.services.route.RouteSearch.FromAndTo;
import com.amap.api.services.route.RouteSearch.OnRoutePlanSearchListener;
import com.amap.api.services.route.RouteSearch.OnRouteSearchListener;
import com.amap.api.services.route.RouteSearch.OnTruckRouteSearchListener;
import com.amap.api.services.route.RouteSearch.RideRouteQuery;
import com.amap.api.services.route.RouteSearch.TruckRouteQuery;
import com.amap.api.services.route.RouteSearch.WalkRouteQuery;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

public class ba implements IRouteSearch {
    private OnRouteSearchListener a;
    private OnTruckRouteSearchListener b;
    private OnRoutePlanSearchListener c;
    private Context d;
    private Handler e;

    public ba(Context context0) {
    }

    static OnRouteSearchListener a(ba ba0) {
    }

    private boolean a(FromAndTo routeSearch$FromAndTo0) {
        return routeSearch$FromAndTo0 == null ? false : routeSearch$FromAndTo0.getFrom() != null && routeSearch$FromAndTo0.getTo() != null;
    }

    static OnTruckRouteSearchListener c(ba ba0) {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public BusRouteResult calculateBusRoute(BusRouteQuery routeSearch$BusRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateBusRouteAsyn(BusRouteQuery routeSearch$BusRouteQuery0) {

        class com.amap.api.services.a.ba.2 implements Runnable {
            final BusRouteQuery a;
            final ba b;

            com.amap.api.services.a.ba.2(ba ba0, BusRouteQuery routeSearch$BusRouteQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public DriveRoutePlanResult calculateDrivePlan(DrivePlanQuery routeSearch$DrivePlanQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateDrivePlanAsyn(DrivePlanQuery routeSearch$DrivePlanQuery0) {

        class com.amap.api.services.a.ba.6 implements Runnable {
            final DrivePlanQuery a;
            final ba b;

            com.amap.api.services.a.ba.6(ba ba0, DrivePlanQuery routeSearch$DrivePlanQuery0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.what = 105;
                message0.arg1 = 18;
                Bundle bundle0 = new Bundle();
                DriveRoutePlanResult driveRoutePlanResult0 = null;
                try {
                    driveRoutePlanResult0 = this.b.calculateDrivePlan(this.a);
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                    label_12:
                        message0.obj = ba.d(this.b);
                        bundle0.putParcelable("result", driveRoutePlanResult0);
                        message0.setData(bundle0);
                        ba.b(this.b).sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                message0.obj = ba.d(this.b);
                bundle0.putParcelable("result", driveRoutePlanResult0);
                message0.setData(bundle0);
                ba.b(this.b).sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public DriveRouteResult calculateDriveRoute(DriveRouteQuery routeSearch$DriveRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateDriveRouteAsyn(DriveRouteQuery routeSearch$DriveRouteQuery0) {

        class com.amap.api.services.a.ba.3 implements Runnable {
            final DriveRouteQuery a;
            final ba b;

            com.amap.api.services.a.ba.3(ba ba0, DriveRouteQuery routeSearch$DriveRouteQuery0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.what = 101;
                message0.arg1 = 1;
                Bundle bundle0 = new Bundle();
                DriveRouteResult driveRouteResult0 = null;
                try {
                    driveRouteResult0 = this.b.calculateDriveRoute(this.a);
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                    label_12:
                        message0.obj = ba.a(this.b);
                        bundle0.putParcelable("result", driveRouteResult0);
                        message0.setData(bundle0);
                        this.b.e.sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                message0.obj = ba.a(this.b);
                bundle0.putParcelable("result", driveRouteResult0);
                message0.setData(bundle0);
                this.b.e.sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public RideRouteResult calculateRideRoute(RideRouteQuery routeSearch$RideRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateRideRouteAsyn(RideRouteQuery routeSearch$RideRouteQuery0) {

        class com.amap.api.services.a.ba.4 implements Runnable {
            final RideRouteQuery a;
            final ba b;

            com.amap.api.services.a.ba.4(ba ba0, RideRouteQuery routeSearch$RideRouteQuery0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.what = 103;
                message0.arg1 = 1;
                Bundle bundle0 = new Bundle();
                RideRouteResult rideRouteResult0 = null;
                try {
                    rideRouteResult0 = this.b.calculateRideRoute(this.a);
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                    label_12:
                        message0.obj = ba.a(this.b);
                        bundle0.putParcelable("result", rideRouteResult0);
                        message0.setData(bundle0);
                        this.b.e.sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                message0.obj = ba.a(this.b);
                bundle0.putParcelable("result", rideRouteResult0);
                message0.setData(bundle0);
                this.b.e.sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public TruckRouteRestult calculateTruckRoute(TruckRouteQuery routeSearch$TruckRouteQuery0) throws AMapException {
        try {
            r.a(this.d);
            if(routeSearch$TruckRouteQuery0 != null) {
                if(this.a(routeSearch$TruckRouteQuery0.getFromAndTo())) {
                    TruckRouteQuery routeSearch$TruckRouteQuery1 = routeSearch$TruckRouteQuery0.clone();
                    TruckRouteRestult truckRouteRestult0 = (TruckRouteRestult)new ak(this.d, routeSearch$TruckRouteQuery1).c();
                    if(truckRouteRestult0 != null) {
                        truckRouteRestult0.setTruckQuery(routeSearch$TruckRouteQuery1);
                    }
                    return truckRouteRestult0;
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        catch(AMapException aMapException0) {
            j.a(aMapException0, "RouteSearch", "calculateDriveRoute");
            throw aMapException0;
        }
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateTruckRouteAsyn(TruckRouteQuery routeSearch$TruckRouteQuery0) {

        class com.amap.api.services.a.ba.5 implements Runnable {
            final TruckRouteQuery a;
            final ba b;

            com.amap.api.services.a.ba.5(ba ba0, TruckRouteQuery routeSearch$TruckRouteQuery0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.what = 104;
                message0.arg1 = 17;
                Bundle bundle0 = new Bundle();
                TruckRouteRestult truckRouteRestult0 = null;
                try {
                    truckRouteRestult0 = this.b.calculateTruckRoute(this.a);
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                    label_12:
                        message0.obj = ba.c(this.b);
                        bundle0.putParcelable("result", truckRouteRestult0);
                        message0.setData(bundle0);
                        this.b.e.sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                message0.obj = ba.c(this.b);
                bundle0.putParcelable("result", truckRouteRestult0);
                message0.setData(bundle0);
                this.b.e.sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public WalkRouteResult calculateWalkRoute(WalkRouteQuery routeSearch$WalkRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void calculateWalkRouteAsyn(WalkRouteQuery routeSearch$WalkRouteQuery0) {

        class com.amap.api.services.a.ba.1 implements Runnable {
            final WalkRouteQuery a;
            final ba b;

            com.amap.api.services.a.ba.1(ba ba0, WalkRouteQuery routeSearch$WalkRouteQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static OnRoutePlanSearchListener d(ba ba0) {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void setOnRoutePlanSearchListener(OnRoutePlanSearchListener routeSearch$OnRoutePlanSearchListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void setOnTruckRouteSearchListener(OnTruckRouteSearchListener routeSearch$OnTruckRouteSearchListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IRouteSearch
    public void setRouteSearchListener(OnRouteSearchListener routeSearch$OnRouteSearchListener0) {
    }
}

