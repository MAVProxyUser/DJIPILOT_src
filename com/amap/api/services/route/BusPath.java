package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class BusPath extends Path implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private boolean b;
    private float c;
    private float d;
    private List e;

    static {
    }

    public BusPath() {
    }

    public BusPath(Parcel parcel0) {
        super(parcel0);
        this.e = new ArrayList();
        this.a = parcel0.readFloat();
        boolean[] arr_z = new boolean[1];
        parcel0.readBooleanArray(arr_z);
        this.b = arr_z[0];
        this.c = parcel0.readFloat();
        this.d = parcel0.readFloat();
        this.e = parcel0.createTypedArrayList(BusStep.CREATOR);
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getBusDistance() {
    }

    public float getCost() {
    }

    public List getSteps() {
    }

    public float getWalkDistance() {
    }

    public boolean isNightBus() {
    }

    public void setBusDistance(float f) {
    }

    public void setCost(float f) {
    }

    public void setNightBus(boolean z) {
    }

    public void setSteps(List list0) {
    }

    public void setWalkDistance(float f) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeFloat(this.a);
        parcel0.writeBooleanArray(new boolean[]{this.b});
        parcel0.writeFloat(this.c);
        parcel0.writeFloat(this.d);
        parcel0.writeTypedList(this.e);
    }

    final class com.amap.api.services.route.BusPath.1 implements Parcelable.Creator {
        com.amap.api.services.route.BusPath.1() {
            super();
        }

        public BusPath a(Parcel parcel0) {
            return new BusPath(parcel0);
        }

        public BusPath[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

