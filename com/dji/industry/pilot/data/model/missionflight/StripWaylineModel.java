package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripWaylineEntity;
import com.dji.industry.pilot.data.model.Model;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;

public class StripWaylineModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private int altitude;
    private WaypointMissionFinishedAction cIU;
    private MissionType cIu;
    private String cKu;
    private float cMG;
    private int cMI;
    private int cMJ;
    private int cMK;
    private MappingCameraModel cML;
    private int cMN;
    private int cMP;
    private int cMX;
    private int cutLength;
    private boolean hasCenterLine;
    private Long id;
    private int leftExtend;
    private int rightExtend;
    private float speed;

    static {
    }

    public StripWaylineModel() {
    }

    protected StripWaylineModel(Parcel parcel0) {
    }

    public Long Ny() {
        return this.id;
    }

    public void Ooooooooooo(float f) {
    }

    public MissionType WM() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        this.cML = mappingCameraModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public WaypointMissionFinishedAction Xs() {
    }

    public String YZ() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
        return this.abr();
    }

    public float aaN() {
    }

    public int aaP() {
    }

    public int aaQ() {
    }

    public MappingCameraModel aaR() {
    }

    public int aaT() {
    }

    public int aaX() {
    }

    public int abq() {
    }

    public StripWaylineEntity abr() {
    }

    public StripWaylineModel abs() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.abs();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void ey(String s) {
    }

    public int getAltitude() {
        return this.altitude;
    }

    public int getBreakIndex() {
    }

    public int getCutLength() {
    }

    public int getLeftExtend() {
        return this.leftExtend;
    }

    public int getRightExtend() {
    }

    public float getSpeed() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isHasCenterLine() {
    }

    public void ka(int v) {
    }

    public void kb(int v) {
    }

    public void kc(int v) {
    }

    public void kd(int v) {
    }

    public void kf(int v) {
    }

    public void ko(int v) {
        this.cMX = v;
    }

    public void setAltitude(int v) {
    }

    public void setCutLength(int v) {
    }

    public void setHasCenterLine(boolean z) {
    }

    public void setLeftExtend(int v) {
    }

    public void setRightExtend(int v) {
    }

    public void setSpeed(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.missionflight.StripWaylineModel.1 implements Parcelable.Creator {
        public StripWaylineModel Kkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public StripWaylineModel[] kp(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.kp(v);
        }
    }

}

