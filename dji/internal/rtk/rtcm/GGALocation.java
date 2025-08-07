package dji.internal.rtk.rtcm;

import dji.common.flightcontroller.LocationCoordinate3D;

public class GGALocation {
    private LocationCoordinate3D fTc;
    private int jKs;
    private int quality;

    public GGALocation(LocationCoordinate3D locationCoordinate3D0, int v, int v1) {
    }

    public LocationCoordinate3D dfM() {
    }

    public int dfN() {
        return this.jKs;
    }

    public int getQuality() {
        return this.quality;
    }

    @Override
    public String toString() {
    }
}

