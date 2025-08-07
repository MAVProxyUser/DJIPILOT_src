package dji.sdk.flighthub.model;

import dji.common.flightcontroller.LocationCoordinate3D;
import java.util.Date;

public final class FlightPathNode {
    private float altitude;
    private String date;
    private int djL;
    private double dmC;
    private String lFT;
    private double latitude;
    private double longitude;
    private float yaw;

    public int anX() {
    }

    public double apK() {
    }

    public LocationCoordinate3D dNZ() {
        return new LocationCoordinate3D(this.latitude, this.longitude, this.altitude);
    }

    public Date getDate() throws Exception {
    }

    public String getDeviceModel() {
    }

    public float getYaw() {
    }

    @Override
    public String toString() {
        return "FlightPathNode{altitude=" + this.altitude + ", date=\'" + this.date + '\'' + ", flightTime=" + this.djL + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", speed=" + this.dmC + ", device=\'" + this.lFT + '\'' + ", yaw=" + this.yaw + '}';
    }
}

