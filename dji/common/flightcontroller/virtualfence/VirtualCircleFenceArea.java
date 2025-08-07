package dji.common.flightcontroller.virtualfence;

public class VirtualCircleFenceArea {
    private double centerLatitude;
    private double centerLongitude;
    private float radius;

    public VirtualCircleFenceArea(double f, double f1, float f2) {
        this.centerLongitude = 0.0;
        this.centerLatitude = 0.0;
        this.radius = 0.0f;
        this.centerLatitude = f;
        this.centerLongitude = f1;
        this.radius = f2;
    }

    public double getCenterLatitude() {
    }

    public double getCenterLongitude() {
    }

    public float getRadius() {
    }
}

