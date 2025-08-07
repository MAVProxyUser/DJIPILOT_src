package dji.common.flightcontroller.flightassistant;

public class SmartTrackPositionInfo {
    public static final class Builder {
        public float alt;
        public double lat;
        public double lng;

        public static Builder aSmartTrackOperatorPositionInfo() {
        }

        public Builder alt(float f) {
        }

        public SmartTrackPositionInfo build() {
            SmartTrackPositionInfo smartTrackPositionInfo0 = new SmartTrackPositionInfo(null);
            SmartTrackPositionInfo.access$102(smartTrackPositionInfo0, this.lng);
            SmartTrackPositionInfo.access$202(smartTrackPositionInfo0, this.alt);
            SmartTrackPositionInfo.access$302(smartTrackPositionInfo0, this.lat);
            return smartTrackPositionInfo0;
        }

        public Builder lat(double f) {
        }

        public Builder lng(double f) {
            this.lng = f;
            return this;
        }
    }

    private float alt;
    private double lat;
    private double lng;

    private SmartTrackPositionInfo() {
    }

    SmartTrackPositionInfo(dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo.1 smartTrackPositionInfo$10) {
    }

    static double access$102(SmartTrackPositionInfo smartTrackPositionInfo0, double f) {
    }

    static float access$202(SmartTrackPositionInfo smartTrackPositionInfo0, float f) {
    }

    static double access$302(SmartTrackPositionInfo smartTrackPositionInfo0, double f) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAlt() {
    }

    public double getLat() {
        return this.lat;
    }

    public double getLng() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo.1 {
    }

}

