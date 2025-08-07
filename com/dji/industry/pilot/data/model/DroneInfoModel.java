package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.DroneInfoEntity;
import java.util.List;

public class DroneInfoModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private WaypointDroneType cHK;
    private DroneHeightModel cHM;
    private boolean cLy;
    private List cameras;
    private Long id;

    static {
    }

    public DroneInfoModel() {
    }

    public DroneInfoModel(Parcel parcel0) {
    }

    public void Illlllllllllll(List list0) {
    }

    public Long Ny() {
    }

    public WaypointDroneType VV() {
    }

    public DroneHeightModel VX() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType waypointDroneType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneHeightModel droneHeightModel0) {
        this.cHM = droneHeightModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DroneCameraModel droneCameraModel0) {
    }

    public boolean ZF() {
        return this.cLy;
    }

    public DroneInfoEntity ZG() {
    }

    public DroneInfoModel ZH() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void Zzzzzzzzz(int v, int v1) {
    }

    public void aJ(boolean z) {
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

    public List getCameras() {
    }

    @Override
    public int hashCode() {
    }

    public DroneCameraModel jA(int v) {
    }

    public void jB(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.DroneInfoModel.1 implements Parcelable.Creator {
        public DroneInfoModel Www(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public DroneInfoModel[] jC(int v) {
            return new DroneInfoModel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.jC(v);
        }
    }

}

