package dji.sdk.flighthub.model;

import dji.common.flightcontroller.LocationCoordinate3D;
import java.util.Date;

public final class RealTimeFlightData {
    private long date;
    private double dmC;
    private float height;
    private String lFT;
    private String lGf;
    private double latitude;
    private double longitude;
    private String sn;
    private float yaw;

    public double apK() {
    }

    public String dNS() {
    }

    public LocationCoordinate3D dNZ() {
        return new LocationCoordinate3D(this.latitude, this.longitude, this.height);
    }

    public String dOd() {
    }

    public Date getDate() {
    }

    public String getSn() {
    }

    public float getYaw() {
    }

    @Override
    public String toString() {
    }
}

