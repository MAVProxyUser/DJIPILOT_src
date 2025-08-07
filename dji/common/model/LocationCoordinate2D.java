package dji.common.model;

import java.io.Serializable;

public class LocationCoordinate2D implements Serializable {
    private static final double HALF_METER_OFFSET;
    public static final double UNKNOWN;
    private final double latitude;
    private final double longitude;

    public LocationCoordinate2D(double f, double f1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isEqualPosition(double f, double f1) {
    }

    public boolean isEqualPosition(LocationCoordinate2D locationCoordinate2D0) {
        return !(locationCoordinate2D0 instanceof LocationCoordinate2D) ? false : ((Math.abs(this.latitude - locationCoordinate2D0.getLatitude()) < 0.000004)) && ((Math.abs(this.longitude - locationCoordinate2D0.getLongitude()) < 0.000004));
    }

    public static boolean isValid(double f, double f1) {
    }

    public boolean isValid() {
    }

    @Override
    public String toString() {
    }
}

