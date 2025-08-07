package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.domain.model.Location3D;
import dji.common.flightcontroller.LocationCoordinate3D;

public interface IWaypointMission {
    WaypointException Kkkkkk(float arg1, float arg2);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, double arg2, int arg3);

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D arg1, int arg2, boolean arg3);

    WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, LocationCoordinate3D arg3, LocationCoordinate3D arg4);

    int bkB();

    float bkC();

    WaypointException bkD();

    Object bkE();

    boolean bkF();

    long getMissionId();

    int getWaypointCount();

    boolean isGimbalElevationOptimizeEnabled();

    int rA(int arg1);

    boolean ry(int arg1);

    boolean rz(int arg1);
}

