package com.dji.industry.pilot.data.model.missionflight;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingCameraEntity;
import com.dji.industry.pilot.data.model.Model;

public class MappingCameraModel implements Parcelable, Model, Cloneable {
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

    public MappingCameraModel() {
    }

    protected MappingCameraModel(Parcel parcel0) {
        this.id = (Long)parcel0.readValue(Long.class.getClassLoader());
        this.name = parcel0.readString();
        this.focalLength = parcel0.readFloat();
        this.cMS = parcel0.readFloat();
        this.cMT = parcel0.readFloat();
        this.imageWidth = parcel0.readInt();
        this.imageHeight = parcel0.readInt();
        this.cMU = parcel0.readFloat();
    }

    public Long Ny() {
    }

    public void Ooooo(float f) {
        this.cMU = f;
    }

    public void Oooooo(float f) {
    }

    public void Ooooooo(float f) {
    }

    public void Oooooooo(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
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

    public MappingCameraEntity abe() {
    }

    public MappingCameraModel abf() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(Float.compare(((MappingCameraModel)object0).focalLength, this.focalLength) != 0) {
                return false;
            }
            if(Float.compare(((MappingCameraModel)object0).cMS, this.cMS) != 0) {
                return false;
            }
            if(Float.compare(((MappingCameraModel)object0).cMT, this.cMT) != 0) {
                return false;
            }
            if(this.imageWidth != ((MappingCameraModel)object0).imageWidth) {
                return false;
            }
            if(this.imageHeight != ((MappingCameraModel)object0).imageHeight) {
                return false;
            }
            if(Float.compare(((MappingCameraModel)object0).cMU, this.cMU) != 0) {
                return false;
            }
            Long long0 = this.id;
            if(long0 != null) {
                if(long0.equals(((MappingCameraModel)object0).id)) {
                    goto label_21;
                }
                return false;
            }
            if(((MappingCameraModel)object0).id != null) {
                return false;
            }
        label_21:
            String s = this.name;
            String s1 = ((MappingCameraModel)object0).name;
            return s != null ? s.equals(s1) : s1 == null;
        }
        return false;
    }

    public float getFocalLength() {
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

    final class com.dji.industry.pilot.data.model.missionflight.MappingCameraModel.1 implements Parcelable.Creator {
        public MappingCameraModel Kkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public MappingCameraModel[] kj(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

