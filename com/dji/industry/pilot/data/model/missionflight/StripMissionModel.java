package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripMissionEntity;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.Model;
import java.util.List;

public class StripMissionModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private List cJR;
    private StripWaylineModel cMW;
    private MissionInfoModel cMy;
    private Long id;

    static {
    }

    public StripMissionModel() {
    }

    protected StripMissionModel(Parcel parcel0) {
        this.id = (Long)parcel0.readValue(Long.class.getClassLoader());
        this.cMy = (MissionInfoModel)parcel0.readParcelable(MissionInfoModel.class.getClassLoader());
        this.cMW = (StripWaylineModel)parcel0.readParcelable(StripWaylineModel.class.getClassLoader());
        this.cJR = parcel0.createTypedArrayList(StripEdgePointModel.CREATOR);
    }

    public void Illlllll(List list0) {
    }

    public Long Ny() {
        return this.id;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0) {
    }

    public List Yv() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public MissionInfoModel aaz() {
    }

    public StripWaylineModel abn() {
        return this.cMW;
    }

    public StripMissionModel abo() {
        StripMissionModel stripMissionModel0;
        try {
            stripMissionModel0 = (StripMissionModel)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            cloneNotSupportedException0.printStackTrace();
            return null;
        }
        StripWaylineModel stripWaylineModel0 = this.cMW;
        if(stripWaylineModel0 != null) {
            stripMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripWaylineModel0.abs());
        }
        MissionInfoModel missionInfoModel0 = this.cMy;
        if(missionInfoModel0 != null) {
            stripMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0.aai());
        }
        stripMissionModel0.Illlllll(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cJR, -..Lambda._y9p8lPLPLwu7h2pN7EpQ3i0nrY.INSTANCE));
        return stripMissionModel0;
    }

    public StripMissionEntity abp() {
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

    final class com.dji.industry.pilot.data.model.missionflight.StripMissionModel.1 implements Parcelable.Creator {
        public StripMissionModel Kkkkkkkkkkkk(Parcel parcel0) {
            return new StripMissionModel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.Kkkkkkkkkkkk(parcel0);
        }

        public StripMissionModel[] kn(int v) {
            return new StripMissionModel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

