package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingMissionEntity;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.Model;
import java.util.List;

public class MappingMissionModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private List cJR;
    private Mapping2DWaylineModel cMV;
    private MissionInfoModel cMy;
    private Long id;

    static {
        MappingMissionModel.CREATOR = new Parcelable.Creator() {
            public MappingMissionModel Kkkkkkkkkkkkkkk(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public MappingMissionModel[] kk(int v) {
                return new MappingMissionModel[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public MappingMissionModel() {
    }

    protected MappingMissionModel(Parcel parcel0) {
    }

    public void Illlllll(List list0) {
        this.cJR = list0;
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
        this.cMy = missionInfoModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    public List Yv() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public MissionInfoModel aaz() {
    }

    public Mapping2DWaylineModel abg() {
    }

    public MappingMissionModel abh() {
    }

    public MappingMissionEntity abi() {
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
        int v = 0;
        int v1 = this.id == null ? 0 : this.id.hashCode();
        int v2 = this.cMy == null ? 0 : this.cMy.hashCode();
        int v3 = this.cMV == null ? 0 : this.cMV.hashCode();
        List list0 = this.cJR;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

