package dji.common.flightcontroller;

public class LocationCoordinate3D {
    private float altitude;
    private double latitude;
    private double longitude;

    public LocationCoordinate3D(double f, double f1, float f2) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    @Override
    public int hashCode() {
    }

    public void setAltitude(float f) {
    }

    public void setLatitude(double f) {
        this.latitude = f;
    }

    public void setLongitude(double f) {
        this.longitude = f;
    }

    @Override
    public String toString() {
        return "LocationCoordinate3D{latitude=" + this.latitude + ", longitude=" + this.longitude + ", altitude=" + this.altitude + '}';
    }
}

