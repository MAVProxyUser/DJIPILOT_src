package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class PoiItemExtension implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;

    static {
    }

    protected PoiItemExtension(Parcel parcel0) {
        this.a = parcel0.readString();
        this.b = parcel0.readString();
    }

    public PoiItemExtension(String s, String s1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getOpentime() {
    }

    public String getmRating() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
    }

    final class com.amap.api.services.poisearch.PoiItemExtension.1 implements Parcelable.Creator {
        public PoiItemExtension a(Parcel parcel0) {
            return new PoiItemExtension(parcel0);
        }

        public PoiItemExtension[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

