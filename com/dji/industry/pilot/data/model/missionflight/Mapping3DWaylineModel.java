package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingWaylineEntity;

public class Mapping3DWaylineModel extends Mapping2DWaylineModel {
    public static final Parcelable.Creator CREATOR;
    private float cMO;
    private int cMP;
    private int cMQ;
    private int cMR;

    static {
    }

    public Mapping3DWaylineModel() {
    }

    protected Mapping3DWaylineModel(Parcel parcel0) {
    }

    public void Ooooooooo(float f) {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public DBEntity ZI() {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public MappingWaylineEntity aaU() {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public Mapping2DWaylineModel aaV() {
        return this.aba();
    }

    public float aaW() {
    }

    public int aaX() {
        return this.cMP;
    }

    public int aaY() {
    }

    public int aaZ() {
    }

    public Mapping3DWaylineModel aba() {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public int describeContents() {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public boolean equals(Object object0) {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public int hashCode() {
    }

    public void kf(int v) {
    }

    public void kg(int v) {
    }

    public void kh(int v) {
    }

    @Override  // com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.missionflight.Mapping3DWaylineModel.1 implements Parcelable.Creator {
        public Mapping3DWaylineModel Kkkkkkkkkkkkkkkkk(Parcel parcel0) {
            return new Mapping3DWaylineModel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public Mapping3DWaylineModel[] ki(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.ki(v);
        }
    }

}

