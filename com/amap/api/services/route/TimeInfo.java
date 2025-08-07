package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class TimeInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private long a;
    private List b;

    static {
    }

    public TimeInfo() {
        this.b = new ArrayList();
    }

    public TimeInfo(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public List getElements() {
    }

    public long getStartTime() {
    }

    public void setElements(List list0) {
        this.b = list0;
    }

    public void setStartTime(long v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.TimeInfo.1 implements Parcelable.Creator {
        public TimeInfo a(Parcel parcel0) {
        }

        public TimeInfo[] a(int v) {
            return null;
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

