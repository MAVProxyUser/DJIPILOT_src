package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.converter.MissionInfoExtConverter;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import dji.common.flightcontroller.rtk.ReferenceStationSource;

public class MissionInfoModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private String cIK;
    private String cIL;
    private ReferenceStationSource cIP;
    private MissionInfoExtModel cIQ;
    private MissionType cIu;
    private long cLS;
    private float cMb;
    private boolean cMc;
    private long createTime;
    private float distance;
    private Long id;
    private double latitude;
    private double longitude;
    private String name;
    private String uuid;

    static {
    }

    public MissionInfoModel() {
    }

    protected MissionInfoModel(Parcel parcel0) {
        this.id = (Long)parcel0.readValue(Long.class.getClassLoader());
        this.uuid = parcel0.readString();
        this.name = parcel0.readString();
        this.createTime = parcel0.readLong();
        this.cLS = parcel0.readLong();
        int v = parcel0.readInt();
        this.cIu = v == -1 ? null : MissionType.values()[v];
        this.cIK = parcel0.readString();
        this.latitude = parcel0.readDouble();
        this.longitude = parcel0.readDouble();
        this.cIL = parcel0.readString();
        this.distance = parcel0.readFloat();
        this.cMb = parcel0.readFloat();
        this.cMc = parcel0.readByte() != 0;
        this.cIP = ReferenceStationSource.find(parcel0.readInt());
        this.cIQ = new MissionInfoExtConverter().en(parcel0.readString());
    }

    public Long Ny() {
    }

    public void O00000000(long v) {
    }

    public MissionType WM() {
        return this.cIu;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
        this.id = long0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoExtModel missionInfoExtModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
    }

    public String Xe() {
    }

    public String Xf() {
    }

    public ReferenceStationSource Xj() {
    }

    public MissionInfoExtModel Xk() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void aP(boolean z) {
    }

    public long aaf() {
    }

    public boolean aag() {
    }

    public MissionInfoEntity aah() {
    }

    public MissionInfoModel aai() {
    }

    public short aaj() {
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

    public void es(String s) {
    }

    public void et(String s) {
    }

    public void eu(String s) {
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getName() {
    }

    public String getUuid() {
    }

    @Override
    public int hashCode() {
    }

    public void setCreateTime(long v) {
        this.createTime = v;
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.MissionInfoModel.1 implements Parcelable.Creator {
        public MissionInfoModel Kkkkkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public MissionInfoModel[] jO(int v) {
            return new MissionInfoModel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

