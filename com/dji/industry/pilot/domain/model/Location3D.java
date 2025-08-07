package com.dji.industry.pilot.domain.model;

public class Location3D extends Location2D {
    private float altitude;

    public Location3D(double f, double f1) {
    }

    public Location3D(double f, double f1, float f2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2) {
        return Math.abs(this.latitude - f) >= 0.000001 || Math.abs(this.longitude - f1) >= 0.000001 || ((double)Math.abs(this.altitude - f2)) >= 0.1;
    }

    public float getAltitude() {
    }

    public void setAltitude(float f) {
    }

    @Override  // com.dji.industry.pilot.domain.model.Location2D
    public String toString() {
        return super.toString() + " Location3D{altitude=" + this.altitude + '}';
    }
}

