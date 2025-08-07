package com.mapbox.mapboxsdk.camera;

import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapbox.mapboxsdk.R.styleable;
import com.mapbox.mapboxsdk.geometry.LatLng;

public final class CameraPosition implements Parcelable {
    public static final class Builder {
        private double bearing;
        private double[] padding;
        private LatLng target;
        private double tilt;
        private double zoom;

        public Builder() {
        }

        public Builder(TypedArray typedArray0) {
            this.bearing = -1.0;
            this.target = null;
            this.tilt = -1.0;
            this.zoom = -1.0;
            this.padding = null;
            if(typedArray0 != null) {
                this.bearing = (double)typedArray0.getFloat(styleable.mapbox_MapView_mapbox_cameraBearing, 0.0f);
                this.target = new LatLng(((double)typedArray0.getFloat(styleable.mapbox_MapView_mapbox_cameraTargetLat, 0.0f)), ((double)typedArray0.getFloat(styleable.mapbox_MapView_mapbox_cameraTargetLng, 0.0f)));
                this.tilt = (double)typedArray0.getFloat(styleable.mapbox_MapView_mapbox_cameraTilt, 0.0f);
                this.zoom = (double)typedArray0.getFloat(styleable.mapbox_MapView_mapbox_cameraZoom, 0.0f);
            }
        }

        public Builder(CameraPosition cameraPosition0) {
        }

        public Builder(CameraPositionUpdate cameraUpdateFactory$CameraPositionUpdate0) {
        }

        public Builder(ZoomUpdate cameraUpdateFactory$ZoomUpdate0) {
        }

        public Builder Kkkkkkkkkkkkkkkk(double f) {
        }

        public Builder Kkkkkkkkkkkkkkkkk(double f) {
        }

        public Builder Kkkkkkkkkkkkkkkkkk(double f) {
            while((f >= 360.0)) {
                f -= 360.0;
            }
            while((f < 0.0)) {
                f += 360.0;
            }
            this.bearing = f;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
        }

        public CameraPosition cpO() {
        }
    }

    public static final Parcelable.Creator CREATOR;
    public final double bearing;
    public static final CameraPosition hZj;
    public final double[] padding;
    public final LatLng target;
    public final double tilt;
    public final double zoom;

    static {
    }

    CameraPosition(LatLng latLng0, double f, double f1, double f2) {
    }

    CameraPosition(LatLng latLng0, double f, double f1, double f2, double[] arr_f) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.camera.CameraPosition.1 implements Parcelable.Creator {
        public CameraPosition[] AN(int v) {
        }

        public CameraPosition Kkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

