package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.EdgePointEntity;
import com.dji.industry.pilot.data.model.Model;

public class EdgePointModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private Long id;
    private int index;
    private double latitude;
    private double longitude;

    static {
    }

    public EdgePointModel() {
    }

    public EdgePointModel(double f, double f1) {
    }

    protected EdgePointModel(Parcel parcel0) {
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
        this.id = long0;
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
        return this.aaL();
    }

    public EdgePointEntity aaL() {
    }

    public EdgePointModel aaM() {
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
        return this.index;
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
        parcel0.writeValue(this.id);
        parcel0.writeDouble(this.latitude);
        parcel0.writeDouble(this.longitude);
        parcel0.writeInt(this.index);
    }

    final class com.dji.industry.pilot.data.model.missionflight.EdgePointModel.1 implements Parcelable.Creator {
        com.dji.industry.pilot.data.model.missionflight.EdgePointModel.1() {
            super();
        }

        public EdgePointModel Kkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public EdgePointModel[] jZ(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

