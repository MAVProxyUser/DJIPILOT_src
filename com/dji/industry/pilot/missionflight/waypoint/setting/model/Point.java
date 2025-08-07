package com.dji.industry.pilot.missionflight.waypoint.setting.model;

import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;

public class Point {
    private int cLe;
    private boolean fCj;
    private boolean fUH;
    private int fUI;
    private PointTurnMode fUJ;
    private float fUK;
    private boolean fUL;
    private boolean fUM;
    private boolean fUN;
    private boolean fUO;
    private boolean fUP;
    private boolean fUQ;
    private boolean fUR;
    private WaypointV2FlightPathMode fUS;
    private boolean fUT;
    private float gimbalPitch;
    private WaypointMissionHeadingMode headingMode;
    private float height;
    private int index;
    private double lat;
    private double lng;
    private float speed;
    private float takeoffHeight;

    public void J(float f) {
        this.height = f - this.takeoffHeight;
    }

    public void K(float f) {
    }

    public void Wwwwwwwwww(double f) {
        this.lng = f;
    }

    public void Wwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode pointTurnMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public int blJ() {
    }

    public boolean bvl() {
    }

    public float bvm() {
        return this.height + this.takeoffHeight;
    }

    public boolean bvn() {
        return this.fUH;
    }

    public int bvo() {
    }

    public float bvp() {
    }

    public boolean bvq() {
    }

    public boolean bvr() {
    }

    public boolean bvs() {
    }

    public PointTurnMode bvt() {
    }

    public boolean bvu() {
        return this.fUQ;
    }

    public WaypointV2FlightPathMode bvv() {
    }

    public boolean bvw() {
    }

    public boolean bvx() {
    }

    public boolean bvy() {
        return this.fUR;
    }

    public boolean bvz() {
    }

    public float getGimbalPitch() {
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public float getHeight() {
    }

    public int getIndex() {
    }

    public double getLat() {
    }

    public double getLng() {
    }

    public float getSpeed() {
        return this.speed;
    }

    public float getTakeoffHeight() {
    }

    public boolean hasImage() {
        return this.fCj;
    }

    public void jE(boolean z) {
    }

    public void jF(boolean z) {
        this.fUH = z;
    }

    public void jG(boolean z) {
    }

    public void jH(boolean z) {
    }

    public void jI(boolean z) {
    }

    public void jJ(boolean z) {
        this.fCj = z;
    }

    public void jK(boolean z) {
        this.fUQ = z;
    }

    public void jL(boolean z) {
    }

    public void jM(boolean z) {
    }

    public void jN(boolean z) {
        this.fUT = z;
    }

    public void setGimbalPitch(float f) {
    }

    public void setHeight(float f) {
    }

    public void setIndex(int v) {
    }

    public void setSpeed(float f) {
    }

    public void setTakeoffHeight(float f) {
    }

    public void tX(int v) {
    }

    public void tY(int v) {
        this.cLe = v;
    }
}

