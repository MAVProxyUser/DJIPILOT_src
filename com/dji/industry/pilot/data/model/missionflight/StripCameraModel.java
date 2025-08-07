package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripCameraEntity;
import com.dji.industry.pilot.data.model.Model;

public class StripCameraModel implements Parcelable, Model, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private float cMS;
    private float cMT;
    private float cMU;
    private float focalLength;
    private Long id;
    private int imageHeight;
    private int imageWidth;
    private String name;

    static {
    }

    public StripCameraModel() {
    }

    protected StripCameraModel(Parcel parcel0) {
    }

    public Long Ny() {
    }

    public void Ooooo(float f) {
    }

    public void Oooooo(float f) {
    }

    public void Ooooooo(float f) {
    }

    public void Oooooooo(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraModel stripCameraModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraModel stripCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public float abb() {
    }

    public float abc() {
    }

    public float abd() {
    }

    public StripCameraEntity abj() {
    }

    public StripCameraModel abk() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.abk();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getFocalLength() {
        return this.focalLength;
    }

    public int getImageHeight() {
    }

    public int getImageWidth() {
    }

    public String getName() {
    }

    @Override
    public int hashCode() {
    }

    public void setImageHeight(int v) {
    }

    public void setImageWidth(int v) {
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.missionflight.StripCameraModel.1 implements Parcelable.Creator {
        public StripCameraModel Kkkkkkkkkkkkkk(Parcel parcel0) {
            return new StripCameraModel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public StripCameraModel[] kl(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

