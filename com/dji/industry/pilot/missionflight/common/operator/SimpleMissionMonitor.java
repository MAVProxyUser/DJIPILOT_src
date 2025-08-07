package com.dji.industry.pilot.missionflight.common.operator;

import dji.common.mission.waypoint.WaypointMissionState;
import java.util.List;

public class SimpleMissionMonitor {
    public interface OnWaypointMonitorListener {
        void onMissionStateChanged(WaypointMissionState arg1, List arg2);
    }

    private static final String TAG;
    private PilotWaypointMissionOperator fxu;
    private OnWaypointMonitorListener fxv;
    private IWaypointMission fxw;
    private boolean fxx;
    private OnMissionStateChangedListener fxy;
    private SimpleWaypointMissionProgressListenerAdapter fxz;

    static {
        SimpleMissionMonitor.TAG = "SimpleMissionMonitor";
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {
    }

    static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleMissionMonitor simpleMissionMonitor0) {
    }

    static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleMissionMonitor simpleMissionMonitor0, IWaypointMission iWaypointMission0) {
    }

    static PilotWaypointMissionOperator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleMissionMonitor simpleMissionMonitor0) {
        return simpleMissionMonitor0.fxu;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWaypointMonitorListener simpleMissionMonitor$OnWaypointMonitorListener0) {
    }

    private void Xxxx(Throwable throwable0) throws Exception {
    }

    static String access$000() {
    }

    private void blA() throws Exception {
    }

    public void destroy() {
    }

    public WaypointMissionState getCurrentState() {
    }

    public static void lambda$kOzJ7bqhwoThF_9zaane-J8renc(SimpleMissionMonitor simpleMissionMonitor0) {
        simpleMissionMonitor0.blA();
    }

    public static void lambda$uBvskWibaMxLpwQcD3Mk93dRu_o(SimpleMissionMonitor simpleMissionMonitor0, Throwable throwable0) {
    }

    public static void lambda$x68tVHQD92UaQstX1oXR0zC8lmE(SimpleMissionMonitor simpleMissionMonitor0, WaypointMissionState waypointMissionState0) {
        simpleMissionMonitor0.onMissionStateChanged(waypointMissionState0);
    }

    private void onMissionStateChanged(WaypointMissionState waypointMissionState0) {
    }

    class com.dji.industry.pilot.missionflight.common.operator.SimpleMissionMonitor.1 extends SimpleWaypointMissionProgressListenerAdapter {
        final SimpleMissionMonitor fxA;

        com.dji.industry.pilot.missionflight.common.operator.SimpleMissionMonitor.1(SimpleMissionMonitor simpleMissionMonitor0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.SimpleWaypointMissionProgressListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
        }
    }

}

