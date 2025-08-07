package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public final class CameraPosition implements Parcelable {
    public static final class Builder {
        private float bearing;
        private LatLng target;
        private float tilt;
        private float zoom;

        public Builder() {
        }

        public Builder(CameraPosition cameraPosition0) {
        }

        public Builder bearing(float f) {
            this.bearing = f;
            return this;
        }

        public CameraPosition build() {
        }

        public Builder target(LatLng latLng0) {
            this.target = latLng0;
            return this;
        }

        public Builder tilt(float f) {
        }

        public Builder zoom(float f) {
        }
    }

    private static final String CLASSNAME;
    public static final CameraPositionCreator CREATOR;
    public final float bearing;
    public final boolean isAbroad;
    public final LatLng target;
    public final float tilt;
    public final float zoom;

    static {
    }

    public CameraPosition(LatLng latLng0, float f, float f1, float f2) {
    }

    public static Builder builder() {
    }

    public static Builder builder(CameraPosition cameraPosition0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof CameraPosition) ? false : (this.target.equals(((CameraPosition)object0).target)) && Float.floatToIntBits(this.zoom) == Float.floatToIntBits(((CameraPosition)object0).zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(((CameraPosition)object0).tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(((CameraPosition)object0).bearing);
    }

    public static final CameraPosition fromLatLngZoom(LatLng latLng0, float f) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeFloat(this.bearing);
        parcel0.writeFloat(((float)this.target.latitude));
        parcel0.writeFloat(((float)this.target.longitude));
        parcel0.writeFloat(this.tilt);
        parcel0.writeFloat(this.zoom);
    }
}

