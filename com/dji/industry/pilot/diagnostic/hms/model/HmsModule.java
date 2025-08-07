package com.dji.industry.pilot.diagnostic.hms.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class HmsModule implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int ddK;
    private final int ddP;

    static {
    }

    public HmsModule(int v, int v1) {
        this.ddK = v;
        this.ddP = v1;
    }

    protected HmsModule(Parcel parcel0) {
    }

    public int alq() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof HmsModule) ? false : this.alq() == ((HmsModule)object0).alq() && this.getComponentIndex() == ((HmsModule)object0).getComponentIndex();
    }

    public int getComponentIndex() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.ddK);
        parcel0.writeInt(this.ddP);
    }

    final class com.dji.industry.pilot.diagnostic.hms.model.HmsModule.1 implements Parcelable.Creator {
        public HmsModule Kkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public HmsModule[] ls(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

