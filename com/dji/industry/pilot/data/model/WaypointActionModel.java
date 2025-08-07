package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.WaypointActionEntity;

public class WaypointActionModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private int accuracy;
    private PilotWaypointActionType cJg;
    private String cJn;
    private int cMw;
    private String cMx;
    private int cameraIndex;
    private Long id;
    private int index;
    private int payloadIndex;
    private int payloadType;

    static {
    }

    public WaypointActionModel() {
    }

    protected WaypointActionModel(Parcel parcel0) {
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType pilotWaypointActionType0) {
    }

    public PilotWaypointActionType XE() {
    }

    public String XM() {
        return this.cJn;
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public String aau() {
    }

    public int aav() {
    }

    public float aaw() {
        return this.accuracy == 0 ? ((float)this.cMw) : ((float)(((double)this.cMw) / Math.pow(10.0, this.accuracy)));
    }

    public WaypointActionEntity aax() {
    }

    public WaypointActionModel aay() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.aay();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public void eG(String s) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void ex(String s) {
        this.cJn = s;
    }

    public int getAccuracy() {
    }

    public int getCameraIndex() {
    }

    public int getIndex() {
    }

    public int getPayloadIndex() {
    }

    public int getPayloadType() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((((((this.id == null ? 0 : this.id.hashCode()) * 0x1F + this.index) * 0x1F + (this.cJg == null ? 0 : this.cJg.hashCode())) * 0x1F + this.cMw) * 0x1F + this.cameraIndex) * 0x1F + this.payloadIndex) * 0x1F + this.payloadType) * 0x1F + (this.cMx == null ? 0 : this.cMx.hashCode())) * 0x1F + this.accuracy) * 0x1F;
        String s = this.cJn;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    public void jR(int v) {
    }

    public void jS(int v) {
    }

    public void jT(int v) {
    }

    public void setAccuracy(int v) {
    }

    public void setCameraIndex(int v) {
        this.cameraIndex = v;
    }

    public void setIndex(int v) {
        this.index = v;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.WaypointActionModel.1 implements Parcelable.Creator {
        public WaypointActionModel Kkkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public WaypointActionModel[] jU(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

