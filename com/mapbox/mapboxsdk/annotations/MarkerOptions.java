package com.mapbox.mapboxsdk.annotations;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapbox.mapboxsdk.geometry.LatLng;

public final class MarkerOptions extends BaseMarkerOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;

    static {
    }

    public MarkerOptions() {
    }

    protected MarkerOptions(Parcel parcel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((LatLng)parcel0.readParcelable(LatLng.class.getClassLoader())));
        this.pH(parcel0.readString());
        this.pI(parcel0.readString());
        if(parcel0.readByte() != 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Icon(parcel0.readString(), ((Bitmap)parcel0.readParcelable(Bitmap.class.getClassLoader()))));
        }
    }

    @Override  // com.mapbox.mapboxsdk.annotations.BaseMarkerOptions
    public BaseMarkerOptions cph() {
        return this.cpu();
    }

    @Override  // com.mapbox.mapboxsdk.annotations.BaseMarkerOptions
    public Marker cpi() {
    }

    public LatLng cpq() {
    }

    public Icon cpr() {
    }

    public MarkerOptions cpu() {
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
            if(this.cpq() != null) {
                if(this.cpq().equals(((MarkerOptions)object0).cpq())) {
                    goto label_8;
                }
                return false;
            }
            if(((MarkerOptions)object0).cpq() != null) {
                return false;
            }
        label_8:
            if(this.getSnippet() != null) {
                if(this.getSnippet().equals(((MarkerOptions)object0).getSnippet())) {
                    goto label_13;
                }
                return false;
            }
            if(((MarkerOptions)object0).getSnippet() != null) {
                return false;
            }
        label_13:
            if(this.cpr() != null) {
                if(this.cpr().equals(((MarkerOptions)object0).cpr())) {
                    return this.getTitle() != null ? this.getTitle().equals(((MarkerOptions)object0).getTitle()) : ((MarkerOptions)object0).getTitle() == null;
                }
                return false;
            }
            if(((MarkerOptions)object0).cpr() != null) {
                return false;
            }
            return this.getTitle() != null ? this.getTitle().equals(((MarkerOptions)object0).getTitle()) : ((MarkerOptions)object0).getTitle() == null;
        }
        return false;
    }

    public String getSnippet() {
        return this.snippet;
    }

    public String getTitle() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.cpq() == null ? 0 : this.cpq().hashCode();
        int v2 = this.getSnippet() == null ? 0 : this.getSnippet().hashCode();
        int v3 = this.cpr() == null ? 0 : this.cpr().hashCode();
        if(this.getTitle() != null) {
            v = this.getTitle().hashCode();
        }
        return (((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.annotations.MarkerOptions.1 implements Parcelable.Creator {
        com.mapbox.mapboxsdk.annotations.MarkerOptions.1() {
            super();
        }

        public MarkerOptions[] AH(int v) {
        }

        public MarkerOptions Kkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

