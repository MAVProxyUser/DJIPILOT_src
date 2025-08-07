package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.CameraActionMode;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.WaypointEntity;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import java.util.List;

public class WaypointModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private List actions;
    private float altitude;
    private WaypointV2FlightPathMode cJa;
    private PointTurnMode cJr;
    private CameraActionMode cJs;
    private List cJz;
    private int cMA;
    private float cMB;
    private boolean cMC;
    private boolean cMD;
    private boolean cME;
    private boolean cMF;
    private float cornerRadius;
    private float gimbalPitch;
    private int heading;
    private WaypointMissionHeadingMode headingMode;
    private Long id;
    private int index;
    private double latitude;
    private double longitude;
    private float speed;

    static {
    }

    public WaypointModel() {
    }

    protected WaypointModel(Parcel parcel0) {
    }

    public void Illllllll(List list0) {
        this.actions = list0;
    }

    public void Illlllllllllllllllllllllll(List list0) {
    }

    public Long Ny() {
    }

    public void Ss(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraActionMode cameraActionMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode pointTurnMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public List XP() {
    }

    public PointTurnMode XW() {
    }

    public CameraActionMode XY() {
    }

    public WaypointV2FlightPathMode Xz() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void aS(boolean z) {
    }

    public void aT(boolean z) {
    }

    public void aU(boolean z) {
    }

    public void aV(boolean z) {
    }

    public boolean aaD() {
    }

    public int aaE() {
    }

    public float aaF() {
    }

    public boolean aaG() {
    }

    public boolean aaH() {
        return this.cME;
    }

    public boolean aaI() {
    }

    public WaypointEntity aaJ() {
    }

    public WaypointModel aaK() {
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

    public List getActions() {
    }

    public float getAltitude() {
    }

    public float getCornerRadius() {
    }

    public float getGimbalPitch() {
    }

    public int getHeading() {
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public int getIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public float getSpeed() {
    }

    @Override
    public int hashCode() {
    }

    public void jW(int v) {
    }

    public void jX(int v) {
    }

    public void setAltitude(float f) {
    }

    public void setCornerRadius(float f) {
    }

    public void setGimbalPitch(float f) {
    }

    public void setIndex(int v) {
    }

    public void setLatitude(double f) {
        this.latitude = f;
    }

    public void setLongitude(double f) {
        this.longitude = f;
    }

    public void setSpeed(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.WaypointModel.1 implements Parcelable.Creator {
        public WaypointModel Kkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public WaypointModel[] jY(int v) {
            return new WaypointModel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

