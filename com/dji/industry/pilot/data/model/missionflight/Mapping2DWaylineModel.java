package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingWaylineEntity;
import com.dji.industry.pilot.data.model.Model;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;

public class Mapping2DWaylineModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private int altitude;
    private WaypointMissionFinishedAction cIU;
    private MissionType cIu;
    private float cMG;
    private float cMH;
    private int cMI;
    private int cMJ;
    private int cMK;
    private MappingCameraModel cML;
    private boolean cMM;
    private int cMN;
    private int direction;
    private Long id;
    private float speed;

    static {
    }

    public Mapping2DWaylineModel() {
    }

    protected Mapping2DWaylineModel(Parcel parcel0) {
    }

    public Long Ny() {
        return this.id;
    }

    public void Oooooooooo(float f) {
    }

    public void Ooooooooooo(float f) {
    }

    public MissionType WM() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public WaypointMissionFinishedAction Xs() {
        return this.cIU;
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void aW(boolean z) {
    }

    public float aaN() {
    }

    public float aaO() {
    }

    public int aaP() {
        return this.cMI;
    }

    public int aaQ() {
    }

    public MappingCameraModel aaR() {
    }

    public boolean aaS() {
    }

    public int aaT() {
    }

    public MappingWaylineEntity aaU() {
        MappingWaylineEntity mappingWaylineEntity0 = new MappingWaylineEntity();
        mappingWaylineEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.id);
        mappingWaylineEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIU);
        mappingWaylineEntity0.Kkkkkkkkkkkkkkkkkk(Integer.valueOf(this.altitude));
        mappingWaylineEntity0.Kkkkkkkkkkkk(Integer.valueOf(this.cMK));
        mappingWaylineEntity0.Kkkkkkkkkkkkkkkkkkk(Integer.valueOf(this.direction));
        mappingWaylineEntity0.Wwwwwwwwwwwwwww(Float.valueOf(this.cMG));
        mappingWaylineEntity0.Wwwwwwwwwwwwwwwwwwwww(Float.valueOf(this.speed));
        mappingWaylineEntity0.Wwwwwwwwwwwww(Float.valueOf(this.cMH));
        mappingWaylineEntity0.Kkkkkkkkkkkkkkkk(Integer.valueOf(this.cMI));
        mappingWaylineEntity0.Kkkkkkkkkkkkkkk(Integer.valueOf(this.cMJ));
        mappingWaylineEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIu);
        mappingWaylineEntity0.Wwwwwwwwwwwwww(Float.valueOf(0.0f));
        mappingWaylineEntity0.Kkkkkkkkkkkkkkkkk(Integer.valueOf(-90));
        Integer integer0 = (int)0;
        mappingWaylineEntity0.Kkkkkkkkkkkkkk(integer0);
        mappingWaylineEntity0.Kkkkkkkkkkkkk(integer0);
        MappingCameraModel mappingCameraModel0 = this.cML;
        if(mappingCameraModel0 != null) {
            mappingWaylineEntity0.Kkkkkkkkkkkkkkkkkk(mappingCameraModel0.Ny());
        }
        mappingWaylineEntity0.Wwwwwwwwwww(Boolean.valueOf(this.cMM));
        mappingWaylineEntity0.Kkkkkkkkkkk(Integer.valueOf(this.cMN));
        return mappingWaylineEntity0;
    }

    public Mapping2DWaylineModel aaV() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAltitude() {
    }

    public int getBreakIndex() {
    }

    public int getDirection() {
    }

    public float getSpeed() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((((((this.id == null ? 0 : this.id.hashCode()) * 0x1F + this.direction) * 0x1F + this.altitude) * 0x1F + (this.speed == 0.0f ? 0 : Float.floatToIntBits(this.speed))) * 0x1F + (this.cMG == 0.0f ? 0 : Float.floatToIntBits(this.cMG))) * 0x1F + (this.cMH == 0.0f ? 0 : Float.floatToIntBits(this.cMH))) * 0x1F + this.cMI) * 0x1F + this.cMJ) * 0x1F + this.cMK) * 0x1F;
        int v2 = this.cIU == null ? 0 : this.cIU.hashCode();
        int v3 = this.cIu == null ? 0 : this.cIu.hashCode();
        MappingCameraModel mappingCameraModel0 = this.cML;
        if(mappingCameraModel0 != null) {
            v = mappingCameraModel0.hashCode();
        }
        return ((((v1 + v2) * 0x1F + v3) * 0x1F + v) * 0x1F + this.cMM) * 0x1F + this.cMN;
    }

    public void ka(int v) {
    }

    public void kb(int v) {
        this.cMJ = v;
    }

    public void kc(int v) {
        this.cMK = v;
    }

    public void kd(int v) {
    }

    public void setAltitude(int v) {
    }

    public void setDirection(int v) {
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel.1 implements Parcelable.Creator {
        public Mapping2DWaylineModel Kkkkkkkkkkkkkkkkkk(Parcel parcel0) {
            return new Mapping2DWaylineModel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public Mapping2DWaylineModel[] ke(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.ke(v);
        }
    }

}

