package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripEdgePointEntity;
import com.dji.industry.pilot.data.model.Model;

public class StripEdgePointModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private Long id;
    private int index;
    private double latitude;
    private double longitude;

    static {
    }

    public StripEdgePointModel() {
    }

    public StripEdgePointModel(double f, double f1) {
    }

    protected StripEdgePointModel(Parcel parcel0) {
        this.id = (Long)parcel0.readValue(Long.class.getClassLoader());
        this.latitude = parcel0.readDouble();
        this.longitude = parcel0.readDouble();
        this.index = parcel0.readInt();
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
        return this.abl();
    }

    public StripEdgePointEntity abl() {
    }

    public StripEdgePointModel abm() {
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

    public int getIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    @Override
    public int hashCode() {
        long v = Double.doubleToLongBits(this.latitude);
        long v1 = Double.doubleToLongBits(this.longitude);
        return (((this.id == null ? 0 : this.id.hashCode()) * 0x1F + ((int)(v ^ v >>> 0x20))) * 0x1F + ((int)(v1 ^ v1 >>> 0x20))) * 0x1F + this.index;
    }

    public void setIndex(int v) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.missionflight.StripEdgePointModel.1 implements Parcelable.Creator {
        com.dji.industry.pilot.data.model.missionflight.StripEdgePointModel.1() {
            super();
        }

        public StripEdgePointModel Kkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public StripEdgePointModel[] km(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

