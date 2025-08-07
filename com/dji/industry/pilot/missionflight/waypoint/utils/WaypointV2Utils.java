package com.dji.industry.pilot.missionflight.waypoint.utils;

import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.converter.PreciseShotInfo;
import com.dji.industry.pilot.data.model.DroneHeightModel;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.missionflight.common.operator.IWaypointMission;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionV2Impl;
import dji.common.mission.waypoint.WaypointTurnMode;
import dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoCameraStateInfo;
import dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo;
import dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo;
import dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam;
import dji.common.mission.waypointv2.Action.WaypointActuator;
import dji.common.mission.waypointv2.Action.WaypointNavigationActionParam;
import dji.common.mission.waypointv2.Action.WaypointV2Action.Builder;
import dji.common.mission.waypointv2.Action.WaypointV2Action;
import dji.common.mission.waypointv2.WaypointV2;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionFinishedAction;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionGotoWaypointMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2HeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2TurnMode;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.LocationUtils;
import java.util.ArrayList;
import java.util.List;

public class WaypointV2Utils {
    private static WaypointV2Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, int v1) {
        return new Builder().setActionID(v).setActuator(ActionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(f, 0)).setTrigger(ActionUtils.tZ(v1)).build();
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0) {
    }

    public static WaypointActionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0) {
    }

    private static WaypointV2Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, int v1) {
    }

    public static WaypointActionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Action waypointV2Action0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, float f) {
    }

    public static PreciseShotInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointNavigationActionParam waypointNavigationActionParam0) {
        PreciseShotInfo preciseShotInfo0 = new PreciseShotInfo();
        NavigationAccurateShootPhotoOperationParam navigationAccurateShootPhotoOperationParam0 = waypointNavigationActionParam0.getParam();
        AccurateShootPhotoCameraStateInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo0 = navigationAccurateShootPhotoOperationParam0.getCameraStateInfo();
        preciseShotInfo0.setFocalDistance(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo0.getFocalDistance());
        preciseShotInfo0.setAfPosition(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo0.getAFPosition());
        AccurateShootPhotoDeviceInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo0 = navigationAccurateShootPhotoOperationParam0.getDeviceInfo();
        preciseShotInfo0.setCameraType(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo0.getCameraType());
        preciseShotInfo0.setGimbalPort(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo0.getGimbalPort());
        AccurateShootPhotoGimbalStateInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo0 = navigationAccurateShootPhotoOperationParam0.getGimbalStateInfo();
        preciseShotInfo0.setGimbalPitch(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo0.getPitch());
        preciseShotInfo0.setGimbalRoll(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo0.getRoll());
        preciseShotInfo0.setGimbalYaw(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo0.getYaw());
        return preciseShotInfo0;
    }

    public static WaypointActionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Action waypointV2Action0) {
    }

    public static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, MissionExecutionRecordModel missionExecutionRecordModel0, double f, boolean z) {
        int v5;
        double f2;
        int v2;
        dji.common.mission.waypointv2.WaypointV2Mission.Builder waypointV2Mission$Builder0 = new dji.common.mission.waypointv2.WaypointV2Mission.Builder();
        WaylineModel waylineModel0 = waypointMissionModel0.aaA();
        WaypointActionModel waypointActionModel0 = null;
        if(waylineModel0 == null) {
            return new WaypointMissionV2Impl(waypointV2Mission$Builder0.build(), null);
        }
        int v = SharedPreferencesUtil.getBoolean("mission_continue_on_rc_lost", false, false);
        waypointV2Mission$Builder0.setAutoFlightSpeed(waylineModel0.getAutoFlightSpeed()).setExitMissionOnRCSignalLostEnabled(((boolean)(v ^ 1))).setFinishedAction(MissionFinishedAction.find(waylineModel0.Xs().value())).setGotoFirstWaypointMode(MissionGotoWaypointMode.find(waylineModel0.Xr().value())).setMissionID(((long)(waypointMissionModel0.aaz().aaj() + 0x8000)));
        if((waylineModel0.getMaxFlightSpeed() > 0.0f)) {
            waypointV2Mission$Builder0.setMaxFlightSpeed(waylineModel0.getMaxFlightSpeed());
        }
        if(Location2D.Wwwwwwwwwwwwwwwwww(waylineModel0.aao(), waylineModel0.aap())) {
            waypointV2Mission$Builder0.setPointOfInterest(new LocationCoordinate2D(waylineModel0.aao(), waylineModel0.aap()));
        }
        double f1 = 0.0;
        DroneHeightModel droneHeightModel0 = waypointMissionModel0.aaA().aan().VX();
        if(droneHeightModel0.isUseAbsolute()) {
            f1 = ((double)droneHeightModel0.getTakeoffHeight()) - f;
        }
        List list0 = waypointMissionModel0.Yg();
        ArrayList arrayList0 = new ArrayList();
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            int v1 = list0.size();
            if(!WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0, v1)) {
                f2 = f1;
                v2 = 0;
            }
            else if(z) {
                v2 = v1 - missionExecutionRecordModel0.WX();
                waypointV2Mission$Builder0.setMissionID(missionExecutionRecordModel0.WQ());
                f2 = f1;
            }
            else {
                v2 = v1 - missionExecutionRecordModel0.WW();
                WaypointModel waypointModel0 = (WaypointModel)list0.get(v2);
                WaypointModel waypointModel1 = (WaypointModel)list0.get(v2 - 1);
                if((LocationUtils.getDistanceInMeterFromTwoGPSLocations(waypointModel0.getLatitude(), waypointModel0.getLongitude(), missionExecutionRecordModel0.WR(), missionExecutionRecordModel0.WS()) > 0.6)) {
                    f2 = f1;
                    dji.common.mission.waypointv2.WaypointV2.Builder waypointV2$Builder0 = new dji.common.mission.waypointv2.WaypointV2.Builder().setCoordinate(new LocationCoordinate2D(missionExecutionRecordModel0.WR(), missionExecutionRecordModel0.WS())).setAltitude(((double)missionExecutionRecordModel0.WT())).setHeading(missionExecutionRecordModel0.getHeading());
                    waypointV2$Builder0.setFlightPathMode(WaypointV2FlightPathMode.GOTO_POINT_STRAIGHT_LINE_AND_STOP);
                    WaypointV2HeadingMode waypointV2MissionTypes$WaypointV2HeadingMode0 = waypointModel1.aaH() ? WaypointV2HeadingMode.find(waylineModel0.getHeadingMode().value()) : WaypointV2HeadingMode.find(waypointModel1.getHeadingMode().value());
                    waypointV2$Builder0.setHeadingMode(waypointV2MissionTypes$WaypointV2HeadingMode0);
                    if(waypointV2MissionTypes$WaypointV2HeadingMode0 == WaypointV2HeadingMode.TOWARD_POINT_OF_INTEREST) {
                        waypointV2$Builder0.setPointOfInterest(new LocationCoordinate2D(waylineModel0.aao(), waylineModel0.aap()));
                    }
                    WaypointTurnMode waypointTurnMode0 = WaypointTurnMode.find(waypointModel1.XW().value());
                    if(waypointModel1.XW() == PointTurnMode.AUTO) {
                        waypointTurnMode0 = WaypointUtils.X(waypointModel1.getHeading(), waypointModel0.getHeading());
                    }
                    waypointV2$Builder0.setTurnMode(WaypointV2TurnMode.find(waypointTurnMode0.value()));
                    waypointV2Mission$Builder0.addWaypoint(waypointV2$Builder0.build());
                    arrayList0.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0.size(), missionExecutionRecordModel0.getGimbalPitch(), 0));
                    if(missionExecutionRecordModel0.isRecording()) {
                        arrayList0.add(new Builder().setActionID(arrayList0.size()).setActuator(ActionUtils.ud(0)).setTrigger(ActionUtils.tZ(0)).build());
                    }
                    else {
                        for(int v3 = v2; v3 >= 0; --v3) {
                            List list1 = ((WaypointModel)list0.get(v3)).getActions();
                            if(WaypointV2Utils.bg(list1)) {
                                break;
                            }
                            if(WaypointV2Utils.bf(list1) != null) {
                                waypointActionModel0 = WaypointV2Utils.bf(list1);
                                break;
                            }
                        }
                        if(waypointActionModel0 != null) {
                            arrayList0.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionModel0, 0, arrayList0.size() - 1));
                        }
                    }
                }
                else {
                    f2 = f1;
                }
            }
            WaypointActionModel waypointActionModel1 = waypointActionModel0;
            int v4 = v2;
            while(v4 < list0.size()) {
                WaypointModel waypointModel2 = (WaypointModel)list0.get(v4);
                WaypointTurnMode waypointTurnMode1 = WaypointTurnMode.find(waypointModel2.XW().value());
                if(waypointModel2.XW() == PointTurnMode.AUTO && v4 < list0.size() - 1) {
                    waypointTurnMode1 = WaypointUtils.X(waypointModel2.getHeading(), ((WaypointModel)list0.get(v4 + 1)).getHeading());
                }
                waypointV2Mission$Builder0.addWaypoint(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel2, waylineModel0, waypointTurnMode1, waypointV2Mission$Builder0.getWaypointCount() == 0, v4 == list0.size() - 1, f2));
                if(waylineModel0.aar()) {
                    if(waypointV2Mission$Builder0.getWaypointCount() == 1) {
                        for(Object object0: waypointModel2.getActions()) {
                            WaypointActionModel waypointActionModel2 = (WaypointActionModel)object0;
                            if(waypointActionModel2.XE() != PilotWaypointActionType.GIMBAL_PITCH && waypointActionModel2.XE() != PilotWaypointActionType.GIMBAL_YAW && waypointActionModel2.XE() != PilotWaypointActionType.PRECISE_SHOT) {
                                continue;
                            }
                            v5 = 1;
                            goto label_79;
                        }
                        v5 = 0;
                    label_79:
                        if(v5 == 0) {
                            arrayList0.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0.size(), waypointModel2.getGimbalPitch(), 0));
                        }
                    }
                    else {
                        arrayList0.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0.size(), waypointModel2.getGimbalPitch(), waypointV2Mission$Builder0.getWaypointCount() - 1));
                    }
                }
                arrayList0.addAll(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel2, waypointModel2.getActions(), waypointV2Mission$Builder0.getWaypointCount() - 1, arrayList0.size() - 1));
                if(WaypointV2Utils.bg(waypointModel2.getActions())) {
                    waypointActionModel1 = null;
                }
                else if(waypointActionModel1 == null) {
                    waypointActionModel1 = WaypointV2Utils.bf(waypointModel2.getActions());
                }
                if(waypointActionModel1 != null) {
                    arrayList0.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionModel1, waypointV2Mission$Builder0.getWaypointCount() - 1, arrayList0.size() - 1));
                }
                ++v4;
            }
        }
        return new WaypointMissionV2Impl(waypointV2Mission$Builder0.build(), arrayList0);
    }

    private static WaypointActuator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, WaypointActionModel waypointActionModel0, int v) {
    }

    private static WaypointV2Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0, int v, int v1) {
    }

    private static WaypointV2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, WaylineModel waylineModel0, WaypointTurnMode waypointTurnMode0, boolean z, boolean z1, double f) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, List list0, int v, int v1) {
    }

    private static WaypointActionModel bf(List list0) {
    }

    private static boolean bg(List list0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.utils.WaypointV2Utils.1 {
        static final int[] fPO;
        static final int[] fVi;

        static {
        }
    }

}

