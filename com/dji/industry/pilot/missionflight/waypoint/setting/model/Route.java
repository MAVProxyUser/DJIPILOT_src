package com.dji.industry.pilot.missionflight.waypoint.setting.model;

import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;

public class Route {
    private WaypointMissionGotoWaypointMode cIT;
    private boolean fUO;
    private boolean fUP;
    private boolean fUR;
    private WaypointV2FlightPathMode fUS;
    private boolean fUU;
    private WaypointMissionHeadingMode fUV;
    private boolean fUW;
    private WaypointMissionFinishedAction finishedAction;
    private WaypointMissionFlightPathMode flightPathMode;
    private float height;
    private float speed;
    private float takeoffHeight;

    public void J(float f) {
        this.height = f - this.takeoffHeight;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Route route0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFlightPathMode waypointMissionFlightPathMode0) {
        this.flightPathMode = waypointMissionFlightPathMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
    }

    public WaypointMissionGotoWaypointMode Xr() {
    }

    public boolean bvA() {
    }

    public WaypointMissionHeadingMode bvB() {
    }

    public boolean bvC() {
    }

    public boolean bvl() {
    }

    public float bvm() {
    }

    public WaypointV2FlightPathMode bvv() {
    }

    public boolean bvw() {
    }

    public boolean bvy() {
    }

    public void co(boolean z) {
    }

    public WaypointMissionFinishedAction getFinishedAction() {
    }

    public WaypointMissionFlightPathMode getFlightPathMode() {
    }

    public float getHeight() {
    }

    public float getSpeed() {
    }

    public float getTakeoffHeight() {
    }

    public void jE(boolean z) {
    }

    public void jL(boolean z) {
    }

    public void jM(boolean z) {
    }

    public void jO(boolean z) {
    }

    public void setHeight(float f) {
    }

    public void setSpeed(float f) {
    }

    public void setTakeoffHeight(float f) {
    }
}

