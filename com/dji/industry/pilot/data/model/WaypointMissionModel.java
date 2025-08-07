package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.WaypointMissionEntity;
import java.util.List;

public class WaypointMissionModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private List cJE;
    private MissionInfoModel cMy;
    private WaylineModel cMz;
    private Long id;

    static {
    }

    public WaypointMissionModel() {
    }

    protected WaypointMissionModel(Parcel parcel0) {
    }

    public void Illlllllll(List list0) {
        this.cJE = list0;
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
        this.id = long0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
        this.cMy = missionInfoModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0) {
    }

    public List Yg() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public WaylineModel aaA() {
        return this.cMz;
    }

    public WaypointMissionEntity aaB() {
    }

    public WaypointMissionModel aaC() {
    }

    public MissionInfoModel aaz() {
        return this.cMy;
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

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.WaypointMissionModel.1 implements Parcelable.Creator {
        public WaypointMissionModel Kkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public WaypointMissionModel[] jV(int v) {
            return new WaypointMissionModel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

