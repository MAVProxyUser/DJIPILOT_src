package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch.BusRouteQuery;
import com.amap.api.services.route.RouteSearch.DrivePlanQuery;
import com.amap.api.services.route.RouteSearch.DriveRouteQuery;
import com.amap.api.services.route.RouteSearch.OnRoutePlanSearchListener;
import com.amap.api.services.route.RouteSearch.OnRouteSearchListener;
import com.amap.api.services.route.RouteSearch.OnTruckRouteSearchListener;
import com.amap.api.services.route.RouteSearch.RideRouteQuery;
import com.amap.api.services.route.RouteSearch.TruckRouteQuery;
import com.amap.api.services.route.RouteSearch.WalkRouteQuery;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

public interface IRouteSearch {
    BusRouteResult calculateBusRoute(BusRouteQuery arg1) throws AMapException;

    void calculateBusRouteAsyn(BusRouteQuery arg1);

    DriveRoutePlanResult calculateDrivePlan(DrivePlanQuery arg1) throws AMapException;

    void calculateDrivePlanAsyn(DrivePlanQuery arg1);

    DriveRouteResult calculateDriveRoute(DriveRouteQuery arg1) throws AMapException;

    void calculateDriveRouteAsyn(DriveRouteQuery arg1);

    RideRouteResult calculateRideRoute(RideRouteQuery arg1) throws AMapException;

    void calculateRideRouteAsyn(RideRouteQuery arg1);

    TruckRouteRestult calculateTruckRoute(TruckRouteQuery arg1) throws AMapException;

    void calculateTruckRouteAsyn(TruckRouteQuery arg1);

    WalkRouteResult calculateWalkRoute(WalkRouteQuery arg1) throws AMapException;

    void calculateWalkRouteAsyn(WalkRouteQuery arg1);

    void setOnRoutePlanSearchListener(OnRoutePlanSearchListener arg1);

    void setOnTruckRouteSearchListener(OnTruckRouteSearchListener arg1);

    void setRouteSearchListener(OnRouteSearchListener arg1);
}

