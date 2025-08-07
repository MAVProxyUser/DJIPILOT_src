package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.WaylineEntity;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;

public class WaylineModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private float altitude;
    private float autoFlightSpeed;
    private WaypointMissionGotoWaypointMode cIT;
    private WaypointMissionFinishedAction cIU;
    private WaypointV2FlightPathMode cJa;
    private double cMr;
    private double cMs;
    private boolean cMt;
    private boolean cMu;
    private DroneInfoModel cMv;
    private WaypointMissionFlightPathMode flightPathMode;
    private WaypointMissionHeadingMode headingMode;
    private Long id;
    private float maxFlightSpeed;
    private int repeatTimes;

    static {
    }

    public WaylineModel() {
    }

    protected WaylineModel(Parcel parcel0) {
    }

    public Long Ny() {
        return this.id;
    }

    public void Sss(float f) {
        this.autoFlightSpeed = f;
    }

    public void Ssss(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFlightPathMode waypointMissionFlightPathMode0) {
        this.flightPathMode = waypointMissionFlightPathMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
        this.cIT = waypointMissionGotoWaypointMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public WaypointMissionGotoWaypointMode Xr() {
    }

    public WaypointMissionFinishedAction Xs() {
    }

    public WaypointV2FlightPathMode Xz() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void aQ(boolean z) {
    }

    public void aR(boolean z) {
        this.cMu = z;
    }

    public boolean aam() {
    }

    public DroneInfoModel aan() {
        return this.cMv;
    }

    public double aao() {
    }

    public double aap() {
        return this.cMs;
    }

    public boolean aaq() {
    }

    public boolean aar() {
    }

    public WaylineEntity aas() {
    }

    public WaylineModel aat() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
    }

    public float getAutoFlightSpeed() {
    }

    public WaypointMissionFlightPathMode getFlightPathMode() {
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public float getMaxFlightSpeed() {
        return this.maxFlightSpeed;
    }

    public int getRepeatTimes() {
    }

    @Override
    public int hashCode() {
    }

    public void setAltitude(float f) {
    }

    public void setDroneInfo(DroneInfoModel droneInfoModel0) {
    }

    public void setRepeatTimes(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.WaylineModel.1 implements Parcelable.Creator {
        public WaylineModel Kkkkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
            return new WaylineModel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.Kkkkkkkkkkkkkkkkkkkkkkk(parcel0);
        }

        public WaylineModel[] jQ(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

