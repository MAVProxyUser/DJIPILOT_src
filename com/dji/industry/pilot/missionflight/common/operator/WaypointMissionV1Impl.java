package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pilot.data.exception.ErrorCode.WaypointError;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.domain.model.Location3D;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.WaypointMission;

public class WaypointMissionV1Impl implements IWaypointMission {
    private static final String TAG;
    WaypointMission fxB;

    public WaypointMissionV1Impl(WaypointMission waypointMission0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException Kkkkkk(float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0, int v, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int bkB() {
        return this.fxB.getWaypointList().size();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public float bkC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException bkD() {
        DJIError dJIError0 = this.fxB.checkParameters();
        if(dJIError0 != null) {
            WaypointError errorCode$WaypointError0 = WaypointError.getWaypointMissionParamsError(dJIError0);
            return errorCode$WaypointError0 == WaypointError.MISSION_PARAM_NOT_VALID ? new WaypointException(errorCode$WaypointError0, new Object[]{WaypointError.getErrorDesc(dJIError0)}) : new WaypointException(errorCode$WaypointError0);
        }
        return null;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public Object bkE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean bkF() {
    }

    public WaypointMission blH() {
        return this.fxB;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public long getMissionId() {
        return (long)this.fxB.getMissionID();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int getWaypointCount() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean isGimbalElevationOptimizeEnabled() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int rA(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean ry(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean rz(int v) {
    }
}

