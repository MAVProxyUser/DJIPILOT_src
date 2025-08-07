package dji.internal.analytics.mission;

import dji.common.mission.MissionState;
import dji.common.mission.followme.FollowMeMission;
import dji.common.mission.hotpoint.HotpointMission;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMission;
import dji.common.mission.panorama.PanoramaMode;
import dji.common.mission.tapfly.TapFlyMission;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointAction;
import dji.common.mission.waypoint.WaypointMission;
import dji.internal.analytics.DJIAnalyticsEngine;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MissionAnalytics {
    private static final String jmR;
    private static final String jmS;
    private static final String jmT;
    private static final String jmU;
    private static final String jmV;
    private static final String jmW;
    private static final String jmX;
    private static final String jmY;
    private static final String jmZ;
    private static final String jnA;
    private static String jnB;
    private static final String jnC;
    private static final String jnD;
    private static final String jnE;
    private static final String jnF;
    private static final String jnG;
    private static final String jnH;
    private static final String jnI;
    private static final String jnJ;
    private static final String jnK;
    private static final String jnL;
    private static final String jnM;
    private static final String jnN;
    private static String jnO;
    private static String jnP;
    private static final String jnQ;
    private static final String jnR;
    private static final String jnS;
    private static final String jnT;
    private static String jnU;
    private static String jnV;
    private static final String jnW;
    private static final String jnX;
    private static final String jnY;
    private static final String jnZ;
    private static final String jna;
    private static final String jnb;
    private static String jnc;
    private static String jnd;
    private static final String jne;
    private static final String jnf;
    private static final String jng;
    private static final String jnh;
    private static String jni;
    private static String jnj;
    private static final String jnk;
    private static final String jnl;
    private static final String jnm;
    private static final String jnn;
    private static final String jno;
    private static String jnp;
    private static String jnq;
    private static final String jnr;
    private static final String jns;
    private static final String jnt;
    private static final String jnu;
    private static final String jnv;
    private static final String jnw;
    private static final String jnx;
    private static final String jny;
    private static final String jnz;
    private static final String joA;
    private static final String joB;
    private static final String joC;
    private static final String joD;
    private static final String joE;
    private static final String joF;
    private static final String joG;
    private static final String joH;
    private static final String joI;
    private static final String joJ;
    private static final String joK;
    private static final String joL;
    private static final String joa;
    private static final String job;
    private static String joc;
    private static String jod;
    private static final String joe;
    private static final String jof;
    private static final String jog;
    private static final String joh;
    private static final String joi;
    private static final String joj;
    private static final String jok;
    private static final String jol;
    private static final String jom;
    private static final String jon;
    private static final String joo;
    private static final String jop;
    private static final String joq;
    private static final String jor;
    private static final String jos;
    private static final String jot;
    private static final String jou;
    private static final String jov;
    private static final String jow;
    private static final String jox;
    private static String joy;
    private static String joz;

    static {
    }

    public static void Il(float f, float f1) {
    }

    public static void Ill(float f, float f1) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("missionType", "IntelligentHotpoint");
        hashMap0.put("currentRadius", Float.valueOf(f));
        hashMap0.put("targetRadius", Float.valueOf(f1));
        hashMap0.put("missionId", "N/A");
    }

    public static void Kkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    public static Map Mmmmmmmmm(String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionState missionState1) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyMission tapFlyMission0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FollowMeMission followMeMission0) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentHotpointMission intelligentHotpointMission0, String s) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMode panoramaMode0) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0) {
        Map map0 = new HashMap();
        if(waypointMission0 != null) {
            map0.put("missionType", "Waypoint");
            map0.put("waypointCount", Integer.valueOf(waypointMission0.getWaypointCount()));
            map0.put("maxFlightSpeed", Float.valueOf(waypointMission0.getMaxFlightSpeed()));
            map0.put("autoFlightSpeed", Float.valueOf(waypointMission0.getAutoFlightSpeed()));
            map0.put("finishedAction", (waypointMission0.getFinishedAction() == null ? "N/A" : waypointMission0.getFinishedAction().name()));
            map0.put("gotoFirstWaypointMode", (waypointMission0.getGotoFirstWaypointMode() == null ? "N/A" : waypointMission0.getGotoFirstWaypointMode().name()));
            map0.put("exitMissionOnRCSignalLost", Boolean.valueOf(waypointMission0.isExitMissionOnRCSignalLostEnabled()));
            map0.put("headingMode", (waypointMission0.getHeadingMode() == null ? "N/A" : waypointMission0.getHeadingMode().name()));
            map0.put("flightPathMode", (waypointMission0.getFlightPathMode() == null ? "N/A" : waypointMission0.getFlightPathMode().name()));
            map0.put("rotateGimbalPitch", Boolean.valueOf(waypointMission0.isGimbalPitchRotationEnabled()));
            map0.put("repeatTimes", Integer.valueOf(waypointMission0.getRepeatTimes()));
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: waypointMission0.getWaypointList()) {
                Waypoint waypoint0 = (Waypoint)object0;
                if(waypoint0 == null) {
                    continue;
                }
                HashMap hashMap0 = new HashMap();
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: waypoint0.waypointActions) {
                    WaypointAction waypointAction0 = (WaypointAction)object1;
                    arrayList1.add((waypointAction0.actionType == null ? "N/A" : waypointAction0.actionType.name()));
                }
                hashMap0.put("actionType", arrayList1);
                arrayList0.add(hashMap0);
            }
            map0.put("waypoints", arrayList0);
            map0.put("missionId", MissionAnalytics.joc);
        }
        return map0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionState missionState1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentHotpointMission intelligentHotpointMission0) {
        MissionAnalytics.jnB = MissionAnalytics.cXy();
        DJIAnalyticsEngine.getInstance().track("Start", "Mission", MissionAnalytics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intelligentHotpointMission0, "IntelligentHotpointGPS"));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyMission tapFlyMission0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    public static void cWU() {
    }

    public static void cWV() {
    }

    private static Map cWW() {
    }

    public static void cWX() {
    }

    public static void cWY() {
        MissionAnalytics.jnj = "FollowMeStop";
        DJIAnalyticsEngine.getInstance().track("FollowMeStop", "Mission", MissionAnalytics.cWZ());
    }

    private static Map cWZ() {
        Map map0 = new HashMap();
        map0.put("missionType", "FollowMe");
        map0.put("missionId", MissionAnalytics.jni);
        map0.put("currentState", MissionAnalytics.jnj);
        return map0;
    }

    public static void cXa() {
    }

    public static void cXb() {
    }

    public static void cXc() {
    }

    private static Map cXd() {
    }

    public static void cXe() {
    }

    public static void cXf() {
    }

    public static void cXg() {
    }

    public static void cXh() {
    }

    public static void cXi() {
    }

    public static void cXj() {
    }

    private static Map cXk() {
    }

    public static void cXl() {
    }

    private static Map cXm() {
    }

    public static void cXn() {
    }

    public static void cXo() {
        MissionAnalytics.joy = "TimelinePause";
        DJIAnalyticsEngine.getInstance().track("TimelinePause", "Mission", MissionAnalytics.cXx());
    }

    public static void cXp() {
    }

    public static void cXq() {
    }

    public static void cXr() {
    }

    public static void cXs() {
    }

    public static void cXt() {
    }

    public static void cXu() {
    }

    public static void cXv() {
    }

    private static Map cXw() {
    }

    private static Map cXx() {
    }

    private static String cXy() {
    }

    public static void vL(String s) {
    }

    public static void vM(String s) {
    }

    public static void vN(String s) {
    }

    private static Map vO(String s) {
    }

    public static void vP(String s) {
    }

    public static void vQ(String s) {
    }

    public static void vR(String s) {
    }

    public static void waypointDownload() {
    }

    public static void waypointLoad() {
    }

    public static void waypointPause() {
    }

    public static void waypointResume() {
    }

    public static void waypointStart() {
    }

    public static void waypointStartFailed(String s) {
    }

    public static void waypointStop() {
    }

    public static void waypointUpload() {
        MissionAnalytics.jod = "WaypointUpload";
        DJIAnalyticsEngine.getInstance().track("WaypointUpload", "Mission", MissionAnalytics.cXw());
    }
}

