package com.dji.mapkit.core.models;

public class DJICameraPosition {
    public static final class Builder {
        private float bearing;
        private DJILatLng gUb;
        private float tilt;
        private float zoom;

        public Builder() {
        }

        public Builder(DJICameraPosition dJICameraPosition0) {
            this.gUb = dJICameraPosition0.gUb;
            this.zoom = dJICameraPosition0.zoom;
            this.tilt = dJICameraPosition0.tilt;
            this.bearing = dJICameraPosition0.bearing;
        }

        public Builder Kkkkkkkk(DJILatLng dJILatLng0) {
        }

        public Builder aq(float f) {
        }

        public Builder ar(float f) {
        }

        public Builder as(float f) {
            this.bearing = f;
            return this;
        }

        public DJICameraPosition bSt() {
        }
    }

    public final float bearing;
    public final DJILatLng gUb;
    public final float tilt;
    public final float zoom;

    private DJICameraPosition() {
    }

    public DJICameraPosition(DJILatLng dJILatLng0, float f) {
    }

    public DJICameraPosition(DJILatLng dJILatLng0, float f, float f1, float f2) {
    }

    public static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
        return new Builder(dJICameraPosition0);
    }

    public static final DJICameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, float f) {
        return new DJICameraPosition(dJILatLng0, f, 0.0f, 0.0f);
    }

    public float bSj() {
        return this.tilt;
    }

    public DJILatLng bSs() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getBearing() {
    }

    public float getZoom() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.gUb == null ? 0 : this.gUb.hashCode();
        int v2 = this.zoom == 0.0f ? 0 : Float.floatToIntBits(this.zoom);
        int v3 = this.tilt == 0.0f ? 0 : Float.floatToIntBits(this.tilt);
        float f = this.bearing;
        if(f != 0.0f) {
            v = Float.floatToIntBits(f);
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
    }
}

