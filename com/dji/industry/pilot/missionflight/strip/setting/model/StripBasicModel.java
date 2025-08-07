package com.dji.industry.pilot.missionflight.strip.setting.model;

import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointMissionFinishedActionOption;

public class StripBasicModel {
    @interface PhotoMode {
    }

    private int altitude;
    private int cMN;
    private int cutDistance;
    private float fGI;
    private int fGJ;
    private final WaypointMissionFinishedActionOption fGK;
    public static final int fGL;
    public static final int fGM;
    private StripCameraType fKu;
    private MappingCameraModel fKv;
    private boolean fKw;
    private int fKx;
    private int fKy;
    private double latitude;
    private int leftExtandDistance;
    private double longitude;
    private int rightExtandDistance;
    private int speed;

    public void Ooooooooooo(float f) {
        this.fGJ = (int)(f * 10.0f);
    }

    public void Wwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
        this.fKu = stripBasicModel0.fKu;
        this.fKv = stripBasicModel0.fKv;
        this.speed = stripBasicModel0.speed;
        this.fGJ = stripBasicModel0.fGJ;
        this.altitude = stripBasicModel0.altitude;
        this.fGI = stripBasicModel0.fGI;
        this.latitude = stripBasicModel0.latitude;
        this.longitude = stripBasicModel0.longitude;
        Object object0 = stripBasicModel0.fGK.getValue();
        this.fGK.setValue(object0);
        this.cMN = stripBasicModel0.cMN;
        this.leftExtandDistance = stripBasicModel0.leftExtandDistance;
        this.rightExtandDistance = stripBasicModel0.rightExtandDistance;
        this.cutDistance = stripBasicModel0.cutDistance;
        this.fKw = stripBasicModel0.fKw;
        this.fKx = stripBasicModel0.fKx;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType stripCameraType0) {
        this.fKu = stripCameraType0;
    }

    public float aaN() {
        return ((float)this.fGJ) * 0.1f;
    }

    public int aaT() {
    }

    public float bqy() {
    }

    public WaypointMissionFinishedActionOption bqz() {
    }

    public StripCameraType bsb() {
    }

    public MappingCameraModel bsc() {
    }

    public int bsd() {
    }

    public boolean bse() {
    }

    public int bsf() {
    }

    public int getAltitude() {
        return this.altitude;
    }

    public int getCutDistance() {
        return this.cutDistance;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public int getLeftExtandDistance() {
    }

    public double getLongitude() {
    }

    public int getRightExtandDistance() {
    }

    public float getSpeed() {
    }

    public void jp(boolean z) {
    }

    public void k(float f) {
    }

    public void kd(int v) {
    }

    public void setAltitude(int v) {
    }

    public void setCutDistance(int v) {
    }

    public void setLatitude(double f) {
        this.latitude = f;
    }

    public void setLeftExtandDistance(int v) {
    }

    public void setLongitude(double f) {
    }

    public void setRightExtandDistance(int v) {
        this.rightExtandDistance = v;
    }

    public void setSpeed(float f) {
    }

    public void setSpeed(int v) {
    }

    @Override
    public String toString() {
    }

    public void tp(int v) {
        this.fKy = v;
    }

    public void tq(int v) {
    }

    public void tr(int v) {
    }
}

