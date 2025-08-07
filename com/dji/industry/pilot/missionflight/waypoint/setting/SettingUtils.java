package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Action;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Point;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Route;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import java.util.ArrayList;
import java.util.List;

public class SettingUtils {
    private static final float fTr;
    public static final float fTs;
    public static final float fTt;
    public static final float fTu;
    public static final float fTv;
    private static final float fTw;

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType pilotWaypointActionType0) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, List list0) {
    }

    private static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, WaypointActionModel waypointActionModel0) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, Route route0) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Route route0) {
    }

    public static Route Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0, Poi poi0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0, Route route0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, Overview overview0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, Point point0) {
        waypointModel0.setLatitude(point0.getLat());
        waypointModel0.setLongitude(point0.getLng());
        waypointModel0.setAltitude(point0.getHeight());
        waypointModel0.setSpeed(point0.getSpeed());
        waypointModel0.aS(point0.bvn());
        waypointModel0.aT(point0.bvr());
        waypointModel0.jW(point0.bvo());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0.bvt());
        waypointModel0.setGimbalPitch(point0.getGimbalPitch());
        waypointModel0.setCornerRadius(point0.bvp());
        waypointModel0.aU(point0.bvs());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((point0.bvs() ? null : point0.getHeadingMode()));
        waypointModel0.aV(point0.bvu());
        if(!point0.bvu()) {
            waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0.bvv());
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, List list0) {
        ArrayList arrayList0 = new ArrayList();
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            for(Object object0: list0) {
                Action action0 = (Action)object0;
                WaypointActionModel waypointActionModel0 = new WaypointActionModel();
                waypointActionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(action0.buR());
                waypointActionModel0.setAccuracy(SettingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(action0.buR()));
                waypointActionModel0.jR(SettingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(action0));
                waypointActionModel0.setCameraIndex(action0.getCameraIndex());
                waypointActionModel0.jT(action0.getPayloadIndex());
                waypointActionModel0.jS(action0.getPayloadType());
                if(action0.buT() != null) {
                    waypointActionModel0.eG(action0.buT().getMediaFileName());
                }
                waypointActionModel0.ex(action0.XM());
                arrayList0.add(waypointActionModel0);
            }
        }
        waypointModel0.Illllllll(arrayList0);
    }

    public static WaylineModel btX() {
        WaylineModel waylineModel0 = new WaylineModel();
        waylineModel0.setAltitude(50.0f);
        waylineModel0.Sss(5.0f);
        waylineModel0.Ssss(15.0f);
        waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode.SAFELY);
        waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction.GO_HOME);
        waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode.AUTO);
        waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFlightPathMode.NORMAL);
        waylineModel0.aQ(true);
        waylineModel0.aR(true);
        waylineModel0.setRepeatTimes(1);
        waylineModel0.setDroneInfo(SettingUtils.btY());
        waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode.GOTO_POINT_STRAIGHT_LINE_AND_STOP);
        return waylineModel0;
    }

    public static DroneInfoModel btY() {
    }

    public static WaypointModel btZ() {
    }

    public static WaypointMissionModel kr(String s) {
        WaypointMissionModel waypointMissionModel0 = new WaypointMissionModel();
        waypointMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingUtils.ks(s));
        waypointMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingUtils.btX());
        waypointMissionModel0.Illlllllll(new ArrayList());
        return waypointMissionModel0;
    }

    public static MissionInfoModel ks(String s) {
    }

    public static Action lambda$xShUvOguSzBpiYIH35yvEsetRPg(WaypointModel waypointModel0, WaypointActionModel waypointActionModel0) {
    }
}

