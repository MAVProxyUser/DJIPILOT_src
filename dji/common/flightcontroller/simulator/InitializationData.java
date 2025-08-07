package dji.common.flightcontroller.simulator;

import dji.common.model.LocationCoordinate2D;

public final class InitializationData {
    private final LocationCoordinate2D location;
    private final int satelliteCount;
    private final int updateFrequency;

    private InitializationData(LocationCoordinate2D locationCoordinate2D0, int v, int v1) {
        this.location = locationCoordinate2D0;
        this.updateFrequency = v;
        this.satelliteCount = v1;
    }

    public static InitializationData createInstance(LocationCoordinate2D locationCoordinate2D0, int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public LocationCoordinate2D getLocation() {
    }

    public int getSatelliteCount() {
    }

    public int getUpdateFrequency() {
    }

    @Override
    public int hashCode() {
    }
}

